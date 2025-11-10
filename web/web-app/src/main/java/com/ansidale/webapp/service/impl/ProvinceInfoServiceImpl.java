package com.ansidale.webapp.service.impl;


import com.ansidale.entity.ProvinceInfo;
import com.ansidale.webapp.mapper.CityInfoMapper;
import com.ansidale.webapp.mapper.DistrictInfoMapper;
import com.ansidale.webapp.mapper.ProvinceInfoMapper;
import com.ansidale.webapp.service.ProvinceInfoService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class ProvinceInfoServiceImpl extends ServiceImpl<ProvinceInfoMapper, ProvinceInfo>
        implements ProvinceInfoService {

    @Autowired
    private ProvinceInfoMapper provinceMapper;
    @Autowired
    private CityInfoMapper cityMapper;
    @Autowired
    private DistrictInfoMapper districtMapper;

    // 内存缓存，线程安全
    private final Map<Long, String> provinceCache = new ConcurrentHashMap<>();
    private final Map<Long, String> cityCache = new ConcurrentHashMap<>();
    private final Map<Long, String> districtCache = new ConcurrentHashMap<>();

    // 项目启动时加载
    @PostConstruct
    public void init() {
        loadAll();
    }

    // 刷新缓存的方法，可以暴露个接口调用
    public void loadAll() {
        provinceCache.clear();
        cityCache.clear();
        districtCache.clear();

        provinceMapper.selectList(null)
                .forEach(p -> provinceCache.put(p.getId(), p.getName()));
        cityMapper.selectList(null)
                .forEach(c -> cityCache.put(Long.valueOf(c.getId()), c.getName()));
        districtMapper.selectList(null)
                .forEach(d -> districtCache.put(Long.valueOf(d.getId()), d.getName()));
        System.out.println(">>> 所有省市区信息已加载到内存");
    }


    public String getProvinceName(Long id) {
        return provinceCache.get(id);
    }

    public String getCityName(Long id) {
        return cityCache.get(id);
    }

    public String getDistrictName(Long id) {
        return districtCache.get(id);
    }
}







