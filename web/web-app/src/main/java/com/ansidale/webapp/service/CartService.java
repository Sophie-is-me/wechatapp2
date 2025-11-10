package com.ansidale.webapp.service;


import com.ansidale.entity.Cart;
import com.ansidale.webapp.Dto.AddCartDto;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author gzh
* @description 针对表【cart(购物车表)】的数据库操作Service
* @createDate 2025-08-21 14:30:04
*/
public interface CartService extends IService<Cart> {

    Cart addCart(AddCartDto addCartDto, Long userId);
}
