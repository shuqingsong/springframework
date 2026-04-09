package com.sqs.springboot.dao;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface UserDao {

    List queryUserList();
    Map queryUserByUserSeq(Map map);
    Long insertUser(Map map);
    Long updateUser(Map map);
    Long deleteUser(Map map);
}
