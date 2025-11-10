package com.ansidale.webadmin.service.impl;


import com.ansidale.entity.Product;
import com.ansidale.utils.allresult.BizException;
import com.ansidale.webadmin.mapper.ProductMapper;
import com.ansidale.webadmin.service.ProductService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * @author gzh
 * @description 针对表【product(商品表)】的数据库操作Service实现
 * @createDate 2025-08-21 13:55:05
 */
@Service
public class ProductServiceImpl extends ServiceImpl<ProductMapper, Product>
        implements ProductService {

    @Override
    public void updateimageurl(Long id, String url) {
        Product product = new Product();
        product.setId(id);
        product.setImageUrl(url);

        try {
            int rows = baseMapper.updateById(product);
            if (rows == 0) {
                log.warn("更新失败，Product不存在");
                throw new BizException(1005, "更新失败，记录不存在");
            }
        } catch (Exception e) {
            log.error("更新图片地址异常");
            throw new BizException(1006, "系统异常，请稍后再试");
        }
    }

}




