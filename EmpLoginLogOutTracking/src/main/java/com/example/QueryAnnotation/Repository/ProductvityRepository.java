package com.example.QueryAnnotation.Repository;


import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.QueryAnnotation.entity.Productvity;
import com.mongodb.internal.connection.Time;
@Repository
public interface ProductvityRepository  extends MongoRepository<Productvity, Object>{
	
//	public Time Gettime();

}
