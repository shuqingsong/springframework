package com.sqs.springboot.controller;

import com.sqs.springboot.domain.City;
import com.sqs.springboot.service.CityService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CityController {

    private static final Logger LOGGER = LoggerFactory.getLogger(CityController.class);
    @Autowired
    private CityService cityService;

    @RequestMapping(value = "/api/queryCityList", method = RequestMethod.GET)
    public List<City> queryCityList() {
        return cityService.queryCityList();
    }

    @RequestMapping(value = "/api/queryCityById/{id}", method = RequestMethod.GET)
    public City queryCityById(@PathVariable("id") Long id) {
        return cityService.queryCityById(id);
    }

    @RequestMapping(value = "/api/queryCityById1", method = RequestMethod.GET)
    public City queryCityById1(@RequestParam("id") Long id) {
        return cityService.queryCityById(id);
    }

    @RequestMapping(value = "/api/insertCity", method = RequestMethod.POST)
    public Long insertCity(@RequestBody City city) {
        return cityService.insertCity(city);
    }

    @RequestMapping(value = "/api/updateCity", method = RequestMethod.PUT)
    public Long updateCity(@RequestBody City city) {
        return cityService.updateCity(city);
    }

    @RequestMapping(value = "/api/deleteCity/{id}", method = RequestMethod.DELETE)
    public Long deleteCity(@PathVariable("id") Long id) {
        return cityService.deleteCity(id);
    }
}
