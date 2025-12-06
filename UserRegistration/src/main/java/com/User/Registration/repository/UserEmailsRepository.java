package com.User.Registration.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.User.Registration.entity.UserEmails;

public interface UserEmailsRepository extends JpaRepository<UserEmails, Integer> {

}
