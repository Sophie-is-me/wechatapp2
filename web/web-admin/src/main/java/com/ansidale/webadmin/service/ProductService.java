package com.ansidale.webadmin.service;


import com.ansidale.entity.Product;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author gzh
* @description 针对表【product(商品表)】的数据库操作Service
* @createDate 2025-08-21 13:55:05
*/
public interface ProductService extends IService<Product> {


    void updateimageurl(Long id, String s);
}