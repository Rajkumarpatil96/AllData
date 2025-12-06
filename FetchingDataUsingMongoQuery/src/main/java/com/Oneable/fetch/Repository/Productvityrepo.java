package com.Oneable.fetch.Repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.repository.Aggregation;
import org.springframework.stereotype.Repository;

import com.Oneable.fetch.entity.Productvity;

@Repository
public class Productvityrepo {
	@Autowired
	MongoTemplate mongoTemplate;

	public List<Productvity> getdata() {
		return mongoTemplate.findAll(Productvity.class);

	}

	public List<Productvity> get(String name) {
		Query query = new Query();
		query.addCriteria(Criteria.where("userid").is(name));

		return mongoTemplate.find(query, Productvity.class);
	

	}
	public Productvity addData(Productvity productvity)
	{
		return mongoTemplate.save(productvity);
		
	}
	
	
}
