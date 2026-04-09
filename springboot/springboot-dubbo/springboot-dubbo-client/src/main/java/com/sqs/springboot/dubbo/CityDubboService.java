package com.sqs.springboot.dubbo;

import com.sqs.springboot.domain.City;

import java.util.List;

/**
 * 城市业务 Dubbo 服务层
 *
 */
public interface CityDubboService {

    List<City> queryCityList();
    City queryCityById(Long id);
    Long insertCity(City city);
    Long updateCity(City city);
    Long deleteCity(Long id);
}
