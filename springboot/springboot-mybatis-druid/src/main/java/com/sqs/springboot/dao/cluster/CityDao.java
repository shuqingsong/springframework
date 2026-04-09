package com.sqs.springboot.dao.cluster;

import org.apache.ibatis.annotations.Mapper;
import com.sqs.springboot.domain.City;
import java.util.List;

@Mapper// 标志为 Mybatis 的 Mapper(方式二)
public interface CityDao {

    List<City> queryCityList();
    City queryCityById(Long id);
    Long insertCity(City city);
    Long updateCity(City city);
    Long deleteCity(Long id);
}

