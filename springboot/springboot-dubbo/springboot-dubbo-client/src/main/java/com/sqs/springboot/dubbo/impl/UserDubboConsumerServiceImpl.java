package com.sqs.springboot.dubbo.impl;

import com.sqs.springboot.dubbo.UserDubboService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.alibaba.dubbo.config.annotation.Reference;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 用户 Dubbo 服务消费者
 *
 */
@Component
@RestController
public class UserDubboConsumerServiceImpl {

    private static final Logger LOGGER = LoggerFactory.getLogger(UserDubboConsumerServiceImpl.class);
    @Reference(version = "1.0.0",timeout = 10000)
    private UserDubboService userDubboService;

    @RequestMapping(value = "/api/queryUserList", method = RequestMethod.GET)
    public List queryUserList() {
        return userDubboService.queryUserList();
    }

    @RequestMapping(value = "/api/queryUserByUserSeq/{userSeq}", method = RequestMethod.GET)
    public Map queryUserByUserSeq(@PathVariable("userSeq") Long userSeq) {
        Map map=new HashMap();
        map.put("UserSeq",userSeq);
        return userDubboService.queryUserByUserSeq(map);
    }

    @RequestMapping(value = "/api/queryUserByUserSeq1", method = RequestMethod.GET)
    public Map queryUserByUserSeq1(@RequestParam("userSeq") Long userSeq) {
        Map map=new HashMap();
        map.put("UserSeq",userSeq);
        return userDubboService.queryUserByUserSeq(map);
    }

    @RequestMapping(value = "/api/insertUser", method = RequestMethod.POST)
    public Long insertUser(@RequestBody Map map) {
        return userDubboService.insertUser(map);
    }

    @RequestMapping(value = "/api/updateUser", method = RequestMethod.PUT)
    public Long updateUser(@RequestBody Map map) {
        return userDubboService.updateUser(map);
    }

    @RequestMapping(value = "/api/deleteUser/{userSeq}", method = RequestMethod.DELETE)
    public Long deleteUser(@PathVariable("userSeq") Long userSeq) {
        Map map=new HashMap();
        map.put("UserSeq",userSeq);
        return userDubboService.deleteUser(map);
    }
}
