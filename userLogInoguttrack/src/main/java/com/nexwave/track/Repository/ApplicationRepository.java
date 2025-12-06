package com.nexwave.track.Repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Repository;

import com.nexwave.track.entity.Application;
@Repository
public class ApplicationRepository {
@Autowired
MongoTemplate mongoTemplate;

public Application newApp(Application application)
{
	return mongoTemplate.save(application);
	
}
public Application updateapp(Application application)
{
	return mongoTemplate.save(application);
	
}
public Application findbyname(String name)
{
	return mongoTemplate.findById(name, Application.class);
}
public List<Application> findAllApp()
{
	return mongoTemplate.findAll(Application.class);
	
}
}
