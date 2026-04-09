package com.sqs.springdatajpa.repository;

import com.sqs.springdatajpa.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepo extends JpaRepository<Role,Long> {
}
