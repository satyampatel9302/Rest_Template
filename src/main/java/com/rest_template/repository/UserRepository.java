package com.rest_template.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rest_template.entity.Todos;


public interface UserRepository extends JpaRepository<Todos, Long> {

}
