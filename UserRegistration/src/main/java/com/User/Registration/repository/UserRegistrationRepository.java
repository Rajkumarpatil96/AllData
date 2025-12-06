package com.User.Registration.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.User.Registration.entity.UserRegistration;

@Repository
public interface UserRegistrationRepository extends JpaRepository<UserRegistration, Integer>{

	@Query(value = "select * from user_registration ur where  user_id =?1", nativeQuery = true)
	UserRegistration getUserByUserId(String userId);
}
