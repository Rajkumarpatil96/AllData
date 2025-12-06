package com.rajkumar.blog.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.rajkumar.blog.entity.User;

public interface UserRepository  extends JpaRepository<User, Integer>{

}
