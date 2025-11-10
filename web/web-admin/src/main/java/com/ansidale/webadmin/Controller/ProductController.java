package com.ansidale.webadmin.Controller;

import com.ansidale.entity.Product;
import com.ansidale.utils.allenum.StateEnum;
import com.ansidale.utils.allresult.Result;
import com.ansidale.webadmin.mapper.ProductMapper;
import com.ansidale.webadmin.service.ProductService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Tag(name = "商品管理接口")
@RestController
@RequestMapping("/admin/product")
public class ProductController {
    @Autowired
    private ProductService productService;
    @Autowired
    private ProductMapper productMapper;

    @DeleteMapping("/deleteById")
    @Operation(summary = "根据商品ID下架商品")
    public Result<Boolean> deleteById(@RequestParam("id") Long id) {
        return Result.success(productService.removeById(id));
    }

    @PostMapping("/restore")
    @Operation(summary = "根据商品ID上架商品")
    public Result<Integer> restore(@RequestParam("id") Long id) {
        return Result.success(productMapper.Shelves(id));
    }
    @PostMapping("/addProduct")
    @Operation(summary = "添加或修改商品信息")
    public Result<Boolean> add(@RequestBody Product product) {
        if (product.getId() == null) {
            return productService.save(product) ? Result.success("添加成功") : Result.error("添加失败");
        } else {
            return productService.updateById(product) ? Result.success("修改成功") : Result.error("修改失败");
        }
    }
    @GetMapping("/getById")
    @Operation(summary = "根据商品ID查询商品信息（包含逻辑删除）")
    public Result<Product> getById(@RequestParam("id") Long id) {
        return Result.success(productMapper.selectAllProduct(id));
    }
    @PostMapping("/avatar")
    @Operation(summary = "修改商品图片")
    public Result<String> updateAvatar(@RequestParam("avatar") MultipartFile avatar, @RequestParam("id") Long id) {
        if (avatar.isEmpty()) {
            return Result.error("文件为空");
        }
        String contentType = avatar.getContentType();
        if (!contentType.startsWith("image/")) {
            return Result.error("文件类型不支持");
        }
        // 保存文件
        String filename = UUID.randomUUID() + "_" + avatar.getOriginalFilename();// 文件名
        String uploadDir = "C:\\Users\\gzh\\Pictures\\uploads"; // 服务器上真实存在的目录
        Path path = Paths.get(uploadDir, filename);// 文件路径
        try {
            Files.copy(avatar.getInputStream(), path, StandardCopyOption.REPLACE_EXISTING);// 保存文件
        } catch (IOException e) {
            return Result.error("保存失败");
        }
        // 更新商品图片信息
        productService.updateimageurl(id, "/uploads/" + filename);
        return Result.success("上传成功");
    }

    @GetMapping("/list")
    @Operation(summary = "根据状态分页查询所有商品")
    public Result<IPage<Product>> list(@RequestParam(name = "current", defaultValue = "1") Integer current,
                                       @RequestParam(name = "size", defaultValue = "10") Integer size,
                                       @RequestParam(name = "state", required = false) StateEnum state) {
        IPage<Product> page = new Page<>(current, size);
        LambdaQueryWrapper<Product> wrapper = new LambdaQueryWrapper<Product>()
                .eq(state != null, Product::getIsDeleted, state != null ? state.getValue() : null);
        productMapper.selectPageWithDeleted(page, wrapper);
        return Result.success(page);
    }


}



