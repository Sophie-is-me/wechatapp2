package com.ansidale.webapp.service;


import com.ansidale.entity.Cart;
import com.ansidale.entity.Product;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author gzh
* @description 针对表【product(商品表)】的数据库操作Service
* @createDate 2025-08-21 14:30:30
*/
public interface ProductService extends IService<Product> {




    IPage<Product> integral(long current, long size, Integer payType);



}
