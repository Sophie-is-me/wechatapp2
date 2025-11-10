package com.ansidale.webapp.service.impl;


import com.ansidale.entity.ProductPayType;
import com.ansidale.webapp.mapper.ProductPayTypeMapper;
import com.ansidale.webapp.service.ProductPayTypeService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
* @author gzh
* @description 针对表【product_pay_type(商品支付类型表)】的数据库操作Service实现
* @createDate 2025-08-21 14:31:34
*/
@Service
public class ProductPayTypeServiceImpl extends ServiceImpl<ProductPayTypeMapper, ProductPayType>
    implements ProductPayTypeService {

}




