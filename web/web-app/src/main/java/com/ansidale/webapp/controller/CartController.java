package com.ansidale.webapp.controller;

import com.ansidale.entity.Cart;
import com.ansidale.utils.loginconfig.LoginUserHolder;
import com.ansidale.utils.allresult.Result;
import com.ansidale.utils.util.AssertUtil;
import com.ansidale.webapp.Dto.AddCartDto;
import com.ansidale.webapp.service.CartService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "购物车接口")
@RestController
@RequestMapping("/app/cart")
public class CartController {
    @Autowired
    private CartService cartService;

    @GetMapping("/getCartById")
    @Operation(summary = "查询全部购物车信息")
    public Result<List<Cart>> getcartlist() {
        Long userId = LoginUserHolder.getLoginUser().getUserId();// 获取当前用户id
        LambdaQueryWrapper<Cart> cartLambdaQueryWrapper =
                new LambdaQueryWrapper<Cart>()
                        .eq(Cart::getUserId, userId);
        return Result.success(cartService.list(cartLambdaQueryWrapper));
    }

    @PostMapping("/addCart")
    @Operation(summary = "添加商品到购物车")
    public Result<Cart> addCart(@RequestBody AddCartDto addCartDto) {
        Long userId = LoginUserHolder.getLoginUser().getUserId();// 获取当前用户id
        return Result.success(cartService.addCart(addCartDto, userId));
    }

    @DeleteMapping("/deleteCart")
    @Operation(summary = "根据商品id删除购物车信息")
    public Result<Boolean> deletecart(@RequestParam("id") Long id) {
        AssertUtil.notNull(id, 10001, "id不能为空");
        LambdaQueryWrapper<Cart> cartLambdaQueryWrapper = new LambdaQueryWrapper<Cart>()
                .eq(Cart::getProductId, id);
        return cartService.remove(cartLambdaQueryWrapper) ? Result.success(true) : Result.error("删除失败，未找到对应商品");
    }
    @DeleteMapping("/deleteAllCart")
    @Operation(summary = "清空购物车")
    public Result<Boolean> deleteallcart() {
        Long userId = LoginUserHolder.getLoginUser().getUserId();// 获取当前用户id
        LambdaQueryWrapper<Cart> cartLambdaQueryWrapper = new LambdaQueryWrapper<Cart>()
                .eq(Cart::getUserId, userId);
        return cartService.remove(cartLambdaQueryWrapper) ? Result.success(true) : Result.error("清空失败");
    }
}
