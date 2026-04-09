package com.sqs.springboot.service;

import java.util.List;
import java.util.Map;

public interface UserService {

    List queryUserList();
    Map queryUserByUserSeq(Map map);
    Long insertUser(Map map);
    Long updateUser(Map map);
    Long deleteUser(Map map);
}
