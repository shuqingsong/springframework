package com.sqs.springboot.controller;

import com.sqs.springboot.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class UserController {

    private static final Logger LOGGER = LoggerFactory.getLogger(UserController.class);
    @Autowired
    private UserService userService;

    @RequestMapping(value = "/api/queryUserList", method = RequestMethod.GET)
    public List queryUserList() {
        return userService.queryUserList();
    }

    @RequestMapping(value = "/api/queryUserByUserSeq/{userSeq}", method = RequestMethod.GET)
    public Map queryUserByUserSeq(@PathVariable("userSeq") Long userSeq) {
        Map map=new HashMap();
        map.put("UserSeq",userSeq);
        return userService.queryUserByUserSeq(map);
    }

    @RequestMapping(value = "/api/queryUserByUserSeq1", method = RequestMethod.GET)
    public Map queryUserByUserSeq1(@RequestParam("userSeq") Long userSeq) {
        Map map=new HashMap();
        map.put("UserSeq",userSeq);
        return userService.queryUserByUserSeq(map);
    }

    @RequestMapping(value = "/api/insertUser", method = RequestMethod.POST)
    public Long insertUser(@RequestBody Map map) {
        return userService.insertUser(map);
    }

    @RequestMapping(value = "/api/updateUser", method = RequestMethod.PUT)
    public Long updateUser(@RequestBody Map map) {
        return userService.updateUser(map);
    }

    @RequestMapping(value = "/api/deleteUser/{userSeq}", method = RequestMethod.DELETE)
    public Long deleteUser(@PathVariable("userSeq") Long userSeq) {
        Map map=new HashMap();
        map.put("UserSeq",userSeq);
        return userService.deleteUser(map);
    }
}
