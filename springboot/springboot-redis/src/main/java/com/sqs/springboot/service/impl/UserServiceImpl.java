package com.sqs.springboot.service.impl;

import com.sqs.springboot.dao.UserDao;
import com.sqs.springboot.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.ValueOperations;
import org.springframework.stereotype.Service;
import com.alibaba.fastjson.JSON;

import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@Service
public class UserServiceImpl implements UserService{

    private static final Logger LOGGER = LoggerFactory.getLogger(UserServiceImpl.class);
    @Autowired
    private UserDao userDao;
    @Autowired
    private RedisTemplate redisTemplate;

    @Override
    public List queryUserList() {
        return userDao.queryUserList();
    }

    @Override
    public Map queryUserByUserSeq(Map map) {
        // 缓存存在，获取用户信息
        String key = "user" + map.get("UserSeq");
        ValueOperations<String, Map> operations = redisTemplate.opsForValue();
        boolean hasKey = redisTemplate.hasKey(key);
        if (hasKey) {
            Map user = operations.get(key);
            LOGGER.info("UserServiceImpl.queryUserByUserSeq() : 从缓存中获取了用户 >> " + JSON.toJSONString(user));
            return user;
        }
        // 缓存不存在，从 DB 中获取用户信息
        Map user=userDao.queryUserByUserSeq(map);
        // DB存在,插入缓存 设置的失效时间是 30 s
        if(null!=user && !user.isEmpty()){
            operations.set(key, user, 30, TimeUnit.SECONDS);
            LOGGER.info("UserServiceImpl.queryUserByUserSeq() : 用户插入缓存 >> " + JSON.toJSONString(user));
        }
        return user;
    }

    @Override
    public Long insertUser(Map map) {
        return userDao.insertUser(map);
    }

    @Override
    public Long updateUser(Map map) {
        // 从 DB 中更新用户信息
        Long num=userDao.updateUser(map);
        // 缓存存在，删除缓存
        String key = "user" + map.get("UserSeq");
        boolean hasKey = redisTemplate.hasKey(key);
        if (hasKey) {
            redisTemplate.delete(key);
            LOGGER.info("UserServiceImpl.updateUser() : 从缓存中删除用户 UserSeq >> " + map.get("UserSeq"));
        }
        return num;
    }

    @Override
    public Long deleteUser(Map map) {
        // 从 DB 中删除用户信息
        Long num=userDao.deleteUser(map);
        // 缓存存在，删除缓存
        String key = "user" + map.get("UserSeq");
        boolean hasKey = redisTemplate.hasKey(key);
        if (hasKey) {
            redisTemplate.delete(key);
            LOGGER.info("UserServiceImpl.deleteUser() : 从缓存中删除用户 UserSeq >> " + map.get("UserSeq"));
        }
        return num;
    }
}
