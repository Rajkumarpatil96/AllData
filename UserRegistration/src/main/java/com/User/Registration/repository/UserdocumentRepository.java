package com.User.Registration.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.User.Registration.entity.UserDoc;

public interface UserdocumentRepository  extends JpaRepository<UserDoc, Integer>{

}
