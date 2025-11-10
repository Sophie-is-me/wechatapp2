package com.ansidale.webapp.service.impl;


import com.ansidale.entity.*;
import com.ansidale.utils.util.AssertUtil;
import com.ansidale.webapp.Dto.OrderDto;
import com.ansidale.webapp.mapper.*;
import com.ansidale.webapp.service.OrdersService;
import com.ansidale.webapp.vo.OrderVo;
import com.ansidale.webapp.vo.productVo;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.SneakyThrows;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;


/**
 * @author gzh
 * @description 针对表【orders(订单表)】的数据库操作Service实现
 * @createDate 2025-08-21 14:30:25
 */
@Service
public class OrdersServiceImpl extends ServiceImpl<OrdersMapper, Orders>
        implements OrdersService {
    @Autowired
    private OrdersMapper ordersMapper;
    @Autowired
    private UserAddressMapper userAddressMapper;
    @Autowired
    private ProductMapper productMapper;
    @Autowired
    private OrderItemMapper orderItemMapper;
    @Autowired
    private UserPointsMapper userPointsMapper;
    @Autowired
    private ProvinceInfoServiceImpl provinceInfoServiceimpl;
    @Autowired
    private StringRedisTemplate redisTemplate;
    @Autowired
    private ObjectMapper objectMapper;


    @SneakyThrows
    @Override
    public IPage<OrderVo> getOrders(Long userId, String status, Long id, Integer current, Integer size) {
        String key = String.format("orders:%d:%s:%d:%d:%d",
                userId, status == null ? "all" : status,
                id == null ? 0 : id,
                current, size);

        // 1. 先查缓存
        String cacheStr = redisTemplate.opsForValue().get(key);
        if (cacheStr != null) {
            // 反序列化为 Page<OrderVo>
            IPage<OrderVo> cacheResult = objectMapper.readValue(
                    cacheStr, new TypeReference<Page<OrderVo>>() {});
            return cacheResult;
        }

        // 2. 查数据库
        IPage<Orders> page = new Page<>(current, size);
        LambdaQueryWrapper<Orders> eq = new LambdaQueryWrapper<Orders>()
                .eq(Orders::getUserId, userId)
                .eq(id != null, Orders::getId, id)
                .eq(status != null, Orders::getOrderStatus, status);

        IPage<Orders> ordersIPage = ordersMapper.selectPage(page, eq);

        // 3. 转换 Order -> OrderVo
        List<OrderVo> orderVoList = new ArrayList<>();
        for (Orders order : ordersIPage.getRecords()) {
            OrderVo vo = new OrderVo();
            BeanUtils.copyProperties(order, vo);
            vo.setProvince(provinceInfoServiceimpl.getProvinceName(order.getProvinceId()));
            vo.setCity(provinceInfoServiceimpl.getCityName(order.getCityId()));
            vo.setCounty(provinceInfoServiceimpl.getDistrictName(order.getCountyId()));

            OrderItem orderItem = orderItemMapper.selectOne(
                    new QueryWrapper<OrderItem>().eq("order_id", order.getId()));
            Product product = productMapper.selectById(orderItem.getProductId());

            productVo productVo = new productVo();
            if (product != null) {
                BeanUtils.copyProperties(product, productVo);
                productVo.setProductCount(orderItem.getProductCount());
            }
            vo.setProductVo(productVo);
            orderVoList.add(vo);
        }

        // 4. 组装分页结果
        IPage<OrderVo> resultPage = new Page<>(current, size, ordersIPage.getTotal());
        resultPage.setRecords(orderVoList);

        // 5. 存缓存（序列化 JSON）
        String json = objectMapper.writeValueAsString(resultPage);
        redisTemplate.opsForValue().set(key, json, 5, TimeUnit.MINUTES);

        return resultPage;
    }


    @Transactional(rollbackFor = Exception.class)//开启事务，只要遇到异常就会回滚
    @Override
    public Long createOrder(Long userId, OrderDto orderDto) {
        Product product = productMapper.selectById(orderDto.getProductId());//根据商品id查询商品
        UserAddress userAddress = userAddressMapper.selectById(orderDto.getAddressId());//根据地址id查询地址
        //生成订单商户号
        String outTradeNo = "ORD" + System.currentTimeMillis() + (int) (Math.random() * 1000);//生成订单商户号
        AssertUtil.notNull(product, 10001, "商品不存在");
        AssertUtil.notNull(userAddress, 10002, "地址不存在");
        //创建订单
        Orders order = new Orders()
                .setUserId(userId)
                .setReceiverName(userAddress.getReceiver())
                .setPhone(userAddress.getPhone())
                .setProvinceId(userAddress.getProvinceId())
                .setCityId(userAddress.getCityId())
                .setCountyId(userAddress.getCountyId())
                .setAddress(userAddress.getAddress())
                .setOutTradeNo(outTradeNo)
                .setTotalPrice(product.getPrice().multiply(BigDecimal.valueOf(orderDto.getCount())))//计算总价
                .setTotalPoints(product.getPoints() * orderDto.getCount());//计算总积分
        ordersMapper.insert(order);
        //创建订单明细
        OrderItem orderItem = new OrderItem()
                .setProductId(orderDto.getProductId())//设置商品id
                .setProductCount(orderDto.getCount())//设置商品数量
                .setOrderId(order.getId())    //设置订单id
                .setProductPrice(product.getPrice())//设置商品价格
                .setProductPoints(product.getPoints());//设置商品积分
        orderItemMapper.insert(orderItem);


        //更新库存
        int update = productMapper.update(null,
                new LambdaUpdateWrapper<Product>()
                        .ge(Product::getStock, orderDto.getCount())
                        .setSql("stock = stock - " + orderDto.getCount())

        );

        AssertUtil.notzero(update, 40001, "库存不足或更新失败");

        //更新用户积分
        int rows = userPointsMapper.update(
                null,
                new LambdaUpdateWrapper<UserPoints>()
                        .eq(UserPoints::getUserId, userId)//过滤条件=userId
                        .ge(UserPoints::getPoints, orderItem.getProductPoints() * orderDto.getCount()) // 保证积分足够>=商品积分*商品数量
                        .setSql("points = points - " + (orderItem.getProductPoints() * orderDto.getCount()))//更新积分设置为points-商品积分*商品数量
        );
        AssertUtil.notzero(rows, 40002, "积分不足或更新失败");

        return order.getId();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean deleteOrder(Long userId, Long id) {
        // 1. 根据订单ID查询订单
        Orders order = ordersMapper.selectById(id);
        AssertUtil.notNull(order, 10001, "订单不存在");
        LambdaQueryWrapper<Orders> ordersLambdaQueryWrapper = new LambdaQueryWrapper<Orders>()
                .eq(Orders::getId, id)
                .eq(Orders::getUserId, userId);
        orderItemMapper.delete(new LambdaQueryWrapper<OrderItem>().eq(OrderItem::getOrderId, id));//删除订单明细

        return ordersMapper.delete(ordersLambdaQueryWrapper) > 0;
    }


}




