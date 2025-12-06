package com.Oneable.fetch.Repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.Oneable.fetch.entity.Productvity;

public interface ProductvityRepository extends MongoRepository<Productvity, String> {
	// List<Productvity>getuserid(String Username);
}
