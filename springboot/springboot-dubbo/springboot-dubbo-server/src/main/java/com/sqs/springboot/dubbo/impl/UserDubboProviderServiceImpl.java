package com.sqs.springboot.dubbo.impl;

import com.alibaba.dubbo.config.annotation.Service;
import com.sqs.springboot.dao.UserDao;
import com.sqs.springboot.dubbo.UserDubboService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Map;

/**
 * 用户业务 Dubbo 服务层实现层
 *
 */
// 注册为 Dubbo 服务
@Service(version = "1.0.0",timeout = 10000)
public class UserDubboProviderServiceImpl implements UserDubboService{

    private static final Logger LOGGER = LoggerFactory.getLogger(UserDubboProviderServiceImpl.class);
    @Autowired
    private UserDao userDao;

    @Override
    public List queryUserList() {
        return userDao.queryUserList();
    }

    @Override
    public Map queryUserByUserSeq(Map map) {
        return userDao.queryUserByUserSeq(map);
    }

    @Override
    public Long insertUser(Map map) {
        return userDao.insertUser(map);
    }

    @Override
    public Long updateUser(Map map) {
        return userDao.updateUser(map);
    }

    @Override
    public Long deleteUser(Map map) {
        return userDao.deleteUser(map);
    }
}
