package com.SpringBootDemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.SpringBootDemo.entity.Passenger;

@Repository
public interface PassengerRepository  extends JpaRepository<Passenger, Long>{
	

}
