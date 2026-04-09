package com.sqs.springboot.dubbo;

import java.util.List;
import java.util.Map;

/**
 * 用户业务 Dubbo 服务层
 *
 */
public interface UserDubboService {

    List queryUserList();
    Map queryUserByUserSeq(Map map);
    Long insertUser(Map map);
    Long updateUser(Map map);
    Long deleteUser(Map map);
}
