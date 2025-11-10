package com.ansidale.webapp.service.impl;


import com.ansidale.entity.Cart;
import com.ansidale.entity.Product;
import com.ansidale.utils.util.AssertUtil;
import com.ansidale.webapp.Dto.AddCartDto;
import com.ansidale.webapp.mapper.CartMapper;
import com.ansidale.webapp.service.CartService;
import com.ansidale.webapp.service.ProductService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

/**
 * @author gzh
 * @description 针对表【cart(购物车表)】的数据库操作Service实现
 * @createDate 2025-08-21 14:30:04
 */
@Service
public class CartServiceImpl extends ServiceImpl<CartMapper, Cart>
        implements CartService {
    @Autowired
    ProductService productService;

    @Autowired
    CartMapper cartMapper;


    @Override
    public Cart addCart(AddCartDto addCartDto, Long userId) {
        Product product = productService.getById(addCartDto.getProductId());// 查询商品
        AssertUtil.notNull(product, 2001, "商品不存在");
        Integer productquantity = addCartDto.getQuantity();// 商品数量
        Cart existingCart = baseMapper.selectOne(
                new QueryWrapper<Cart>()
                        .eq("user_id", userId)
                        .eq("product_id", addCartDto.getProductId()));// 查询购物车中是否存在该商品
        if (existingCart != null) {
            int updated = cartMapper.update(
                    null,
                    new LambdaUpdateWrapper<Cart>()
                            .eq(Cart::getUserId, userId)
                            .eq(Cart::getProductId, addCartDto.getProductId())
                            // 保证更新后的数量不超过库存
                            .le(Cart::getQuantity, product.getStock() - addCartDto.getQuantity())//购物车商品数量+新增商品数量<=库存
                            .set(Cart::getQuantity, existingCart.getQuantity() + productquantity)
                            .set(Cart::getTotalPrice, product.getPrice().multiply(new BigDecimal(existingCart.getQuantity() + productquantity)))// 总价
                            .set(Cart::getTotalPoints, product.getPoints() * (existingCart.getQuantity() + productquantity))//总积分
            );
            AssertUtil.notzero(updated, 2002, "库存不足或更新失败");//封装了一个断言工具类
            return existingCart;
        }
        //新增购物车记录
        Cart cart = new Cart();
        BeanUtils.copyProperties(addCartDto, cart);
        cart.setUserId(userId);
        cart.setTotalPrice(product.getPrice().multiply(new BigDecimal(productquantity)));// 总价
        cart.setTotalPoints(product.getPoints() * productquantity);// 总积分
        this.save(cart);// 新增购物车
        return cart;
    }
}




