package com.nexwave.track.Repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Repository;

import com.nexwave.track.entity.Users;

@Repository
public class UsersRepository {
	
	@Autowired
	MongoTemplate mongoTemplate;
	
	public Users createuser(Users user)
	{
		
		return mongoTemplate.save(user);
		
	}
	public List<Users> getAlluser()
	{
		
		List<Users> users = new ArrayList<>();
		List<Users> userall = mongoTemplate.findAll(Users.class,"users");
		for(Users user:userall)
		{
			users.add(user);
		}
		return  users;
		
	}
	
	public Users getuserByid(int id)
	{
		return mongoTemplate.findById(id, Users.class);
		
	}
	public Users updateuser(Users user)
	{
		
		return mongoTemplate.save(user);
		
	}
//	public Users deleteUsers(int id)
//	{
//		return mongoTemplate.rem
//		
//	}
	
//	public Users findBytime(Date Startdate)
//	
//	{
//		Query query = Query.query(Criteria.where(...));
//		query.fields().include("startdate");
//		return mongoTemplate.find(query, Users.class);
//	}
	

}
