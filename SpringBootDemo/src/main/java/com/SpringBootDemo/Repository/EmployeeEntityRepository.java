package com.SpringBootDemo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.SpringBootDemo.model.EmployeeEntity;
@Repository
public interface EmployeeEntityRepository extends JpaRepository<EmployeeEntity, Integer>{

}
