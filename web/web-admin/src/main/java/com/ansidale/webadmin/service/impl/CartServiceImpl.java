package com.ansidale.webadmin.service.impl;


import com.ansidale.entity.Cart;
import com.ansidale.webadmin.service.CartService;
import com.ansidale.webadmin.mapper.CartMapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
* @author gzh
* @description 针对表【cart(购物车表)】的数据库操作Service实现
* @createDate 2025-08-21 13:54:29
*/
@Service
public class CartServiceImpl extends ServiceImpl<CartMapper, Cart>
    implements CartService{

}




