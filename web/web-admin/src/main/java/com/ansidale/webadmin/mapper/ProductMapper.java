package com.ansidale.webadmin.mapper;

import com.ansidale.entity.Product;
import com.ansidale.utils.allresult.Result;
import com.baomidou.mybatisplus.core.conditions.Wrapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Constants;
import io.swagger.v3.oas.annotations.Operation;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * @author gzh
 * @description 针对表【product(商品表)】的数据库操作Mapper
 * @createDate 2025-08-21 13:55:05
 * @Entity com.ansidale.webadmin.com.ansidale.webadmin.Product
 */
public interface ProductMapper extends BaseMapper<Product> {


    @Select("SELECT * FROM product WHERE id = #{id}")
    Product selectAllProduct(Long id);

    @Update("UPDATE product SET is_deleted = 0 WHERE id = #{id} AND is_deleted = 1")
    int Shelves(@Param("id") Long id);

    @Select("<script>" +
            "SELECT * FROM product" +
            "<where>" +
            "<if test='ew != null'>" +
            "${ew.sqlSegment}" + // Wrapper 条件
            "</if>" +
            "</where>" +
            "</script>")
    IPage<Product> selectPageWithDeleted(IPage<Product> page, @Param(Constants.WRAPPER) Wrapper<Product> ew);}




