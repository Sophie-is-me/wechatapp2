package com.ansidale.webapp.service.impl;


import com.ansidale.entity.Cart;
import com.ansidale.entity.Product;
import com.ansidale.webapp.mapper.ProductMapper;
import com.ansidale.webapp.service.ProductService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.apache.ibatis.javassist.expr.NewArray;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

/**
 * @author gzh
 * @description 针对表【product(商品表)】的数据库操作Service实现
 * @createDate 2025-08-21 14:30:30
 */
@Service
public class ProductServiceImpl extends ServiceImpl<ProductMapper, Product>
        implements ProductService {
    @Autowired
    private ProductMapper productMapper;


    @Override
    public IPage<Product> integral(long current, long size, Integer payType) {
        IPage<Product> page = new Page<>(current, size);
        LambdaQueryWrapper<Product> productLambdaQueryWrapper = new LambdaQueryWrapper<Product>()
        .eq(Product::getPayType, payType);
        productMapper.selectPage(page, productLambdaQueryWrapper);
        return page;



    }



}




