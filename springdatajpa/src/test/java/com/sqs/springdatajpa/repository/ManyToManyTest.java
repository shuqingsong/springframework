package com.sqs.springdatajpa.repository;

import com.sqs.springdatajpa.entity.Customer;
import com.sqs.springdatajpa.entity.Linkman;
import com.sqs.springdatajpa.entity.Role;
import com.sqs.springdatajpa.entity.User;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.context.junit4.SpringRunner;

import javax.transaction.Transactional;

@RunWith(SpringRunner.class)
@SpringBootTest
public class ManyToManyTest {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private RoleRepo roleRepo;

    @Test
    @Transactional
    @Rollback(false)
    public void delete(){
        userRepo.deleteById(5L);
    }


}
