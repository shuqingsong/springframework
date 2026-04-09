package com.sqs.springboot.service.impl;

import com.sqs.springboot.domain.City;
import com.sqs.springboot.dao.CityDao;
import com.sqs.springboot.service.CityService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
public class CityServiceImpl implements CityService{

    private static final Logger LOGGER = LoggerFactory.getLogger(CityServiceImpl.class);
    @Autowired
    private CityDao cityDao;
    @Autowired
    private RedisTemplate redisTemplate;

    @Override
    public List<City> queryCityList() {
        return cityDao.queryCityList();
    }

    @Override
    public City queryCityById(Long id) {
        // 缓存存在，获取城市信息
        String key = "city_" + id;
        ValueOperations<String, City> operations = redisTemplate.opsForValue();
        boolean hasKey = redisTemplate.hasKey(key);
        if (hasKey) {
            City city = operations.get(key);
            LOGGER.info("CityServiceImpl.queryCityById() : 从缓存中获取了城市 >> " + city.toString());
            return city;
        }
        // 缓存不存在，从 DB 中获取城市信息
        City city=cityDao.queryCityById(id);
        // DB存在,插入缓存 设置的失效时间是 30 s
        if(null!=city){
            operations.set(key, city, 30, TimeUnit.SECONDS);
            LOGGER.info("CityServiceImpl.queryCityById() : 城市插入缓存 >> " + city.toString());
        }
        return city;
    }

    @Override
    public Long insertCity(City city) {
        return cityDao.insertCity(city);
    }

    @Override
    public Long updateCity(City city) {
        // 从 DB 中更新城市信息
        Long num=cityDao.updateCity(city);
        // 缓存存在，删除缓存
        String key = "city_" + city.getId();
        boolean hasKey = redisTemplate.hasKey(key);
        if (hasKey) {
            redisTemplate.delete(key);
            LOGGER.info("CityServiceImpl.updateCity() : 从缓存中删除城市 ID >> " + city.getId());
        }
        return num;
    }

    @Override
    public Long deleteCity(Long id) {
        // 从 DB 中删除城市信息
        Long num=cityDao.deleteCity(id);
        // 缓存存在，删除缓存
        String key = "city_" + id;
        boolean hasKey = redisTemplate.hasKey(key);
        if (hasKey) {
            redisTemplate.delete(key);
            LOGGER.info("CityServiceImpl.deleteCity() : 从缓存中删除城市 ID >> " + id);
        }
        return num;
    }
}
