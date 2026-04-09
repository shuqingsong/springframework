package com.sqs.springboot.service;

import com.sqs.springboot.domain.City;

import java.util.List;

public interface CityService {

    List<City> queryCityList();
    City queryCityById(Long id);
    Long insertCity(City city);
    Long updateCity(City city);
    Long deleteCity(Long id);
}
