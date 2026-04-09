package com.sqs.springboot.service.impl;

import com.sqs.springboot.domain.City;
import com.sqs.springboot.dao.cluster.CityDao;
import com.sqs.springboot.service.CityService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CityServiceImpl implements CityService{

    private static final Logger LOGGER = LoggerFactory.getLogger(CityServiceImpl.class);
    @Autowired
    private CityDao cityDao;

    @Override
    public List<City> queryCityList() {
        return cityDao.queryCityList();
    }

    @Override
    public City queryCityById(Long id) {
        return cityDao.queryCityById(id);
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
