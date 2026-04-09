package com.sqs.springboot.service.impl;

import com.sqs.springboot.dao.master.UserDao;
import com.sqs.springboot.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class UserServiceImpl implements UserService{

    private static final Logger LOGGER = LoggerFactory.getLogger(UserServiceImpl.class);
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
