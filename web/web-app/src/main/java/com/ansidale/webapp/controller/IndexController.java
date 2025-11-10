package com.ansidale.webapp.controller;

import com.ansidale.entity.Cart;
import com.ansidale.entity.Product;
import com.ansidale.utils.util.AssertUtil;
import com.ansidale.utils.loginconfig.LoginUserHolder;
import com.ansidale.utils.allresult.Result;
import com.ansidale.webapp.Dto.AddCartDto;
import com.ansidale.webapp.service.CartService;
import com.ansidale.webapp.service.ProductService;
import com.baomidou.mybatisplus.core.metadata.IPage;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Tag(name = "首页商品展示接口")
@RestController
@RequestMapping("/app/index")
public class IndexController {

    @Autowired
    private ProductService productService;

    @GetMapping("/Integral")
    @Operation(summary = "分页查询商品信息 1=积分，2=积分+现金")
    public Result<IPage<Product>> integral(@RequestParam(name = "current", defaultValue = "1") Integer current,
                                           @RequestParam(name = "size", defaultValue = "10") Integer size,
                                           @RequestParam(name = "payType", defaultValue = "1") Integer payType) {
        return Result.success(productService.integral(current, size,payType));
    }

    @GetMapping("/getProductById")
    @Operation(summary = "根据商品ID查询商品信息")
    public Result<Product> getProductById(@RequestParam("id") Long id) {
        Product byId = productService.getById(id);
        AssertUtil.notNull(byId, 2001, "商品不存在");
        return Result.success(byId);
    }
}