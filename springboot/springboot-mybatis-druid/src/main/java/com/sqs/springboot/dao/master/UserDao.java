package com.sqs.springboot.dao.master;

import org.apache.ibatis.annotations.Mapper;
import java.util.List;
import java.util.Map;

@Mapper// 标志为 Mybatis 的 Mapper(方式二)
public interface UserDao {

    List queryUserList();
    Map queryUserByUserSeq(Map map);
    Long insertUser(Map map);
    Long updateUser(Map map);
    Long deleteUser(Map map);
}
