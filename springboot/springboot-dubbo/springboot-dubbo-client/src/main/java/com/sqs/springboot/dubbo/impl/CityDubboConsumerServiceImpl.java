package com.sqs.springboot.dubbo.impl;

import com.sqs.springboot.domain.City;
import com.sqs.springboot.dubbo.CityDubboService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.alibaba.dubbo.config.annotation.Reference;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 城市 Dubbo 服务消费者
 *
 */
@Component
@RestController
public class CityDubboConsumerServiceImpl {

    private static final Logger LOGGER = LoggerFactory.getLogger(CityDubboConsumerServiceImpl.class);
    @Reference(version = "1.0.0",timeout = 10000)
    CityDubboService cityDubboService;

    @RequestMapping(value = "/api/queryCityList", method = RequestMethod.GET)
    public List<City> queryCityList() {
        return cityDubboService.queryCityList();
    }

    @RequestMapping(value = "/api/queryCityById/{id}", method = RequestMethod.GET)
    public City queryCityById(@PathVariable("id") Long id) {
        return cityDubboService.queryCityById(id);
    }

    @RequestMapping(value = "/api/queryCityById1", method = RequestMethod.GET)
    public City queryCityById1(@RequestParam("id") Long id) {
        return cityDubboService.queryCityById(id);
    }

    @RequestMapping(value = "/api/insertCity", method = RequestMethod.POST)
    public Long insertCity(@RequestBody City city) {
        return cityDubboService.insertCity(city);
    }

    @RequestMapping(value = "/api/updateCity", method = RequestMethod.PUT)
    public Long updateCity(@RequestBody City city) {
        return cityDubboService.updateCity(city);
    }

    @RequestMapping(value = "/api/deleteCity/{id}", method = RequestMethod.DELETE)
    public Long deleteCity(@PathVariable("id") Long id) {
        return cityDubboService.deleteCity(id);
    }
}
