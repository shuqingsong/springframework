package com.sqs.springboot.dao;

import com.sqs.springboot.domain.City;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CityDao {

    List<City> queryCityList();
    City queryCityById(Long id);
    Long insertCity(City city);
    Long updateCity(City city);
    Long deleteCity(Long id);
}

