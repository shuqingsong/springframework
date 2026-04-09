package com.sqs.springboot.dubbo.impl;

import com.alibaba.dubbo.config.annotation.Service;
import com.sqs.springboot.dao.CityDao;
import com.sqs.springboot.domain.City;
import com.sqs.springboot.dubbo.CityDubboService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

/**
 * 城市业务 Dubbo 服务层实现层
 *
 */
// 注册为 Dubbo 服务
@Service(version = "1.0.0",timeout = 10000)
public class CityDubboProviderServiceImpl implements CityDubboService {

    private static final Logger LOGGER = LoggerFactory.getLogger(CityDubboProviderServiceImpl.class);
    @Autowired
    private CityDao cityDao;

    @Override
    public List<City> queryCityList() {
        return cityDao.queryCityList();
    }

    @Override
    public City queryCityById(Long id) {
        City city=cityDao.queryCityById(id);
        return city;
    }

    @Override
    public Long insertCity(City city) {
        return cityDao.insertCity(city);
    }

    @Override
    public Long updateCity(City city) {
        return cityDao.updateCity(city);
    }

    @Override
    public Long deleteCity(Long id) {
        return cityDao.deleteCity(id);
    }
}
