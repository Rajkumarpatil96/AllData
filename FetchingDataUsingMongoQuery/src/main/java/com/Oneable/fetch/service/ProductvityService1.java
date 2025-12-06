package com.Oneable.fetch.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.bson.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.convert.MongoConverter;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.Oneable.fetch.Repository.ProductvityRepository;
import com.Oneable.fetch.entity.Productvity;
import com.mongodb.client.AggregateIterable;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
@Component
public class ProductvityService1 implements ServiceDao{
	
	@Autowired
	MongoClient client;
	@Autowired
	MongoConverter converter;
	
	
	
	@Override
	public List<Productvity> getemployee(String Username) {
		System.out.println(Username);
    List<Productvity>search=new ArrayList<>();
		
		MongoDatabase database = client.getDatabase("Nexwave");
		MongoCollection<Document> collection = database.getCollection("Dummydata");
		AggregateIterable<Document> result = collection.aggregate(Arrays.asList(new Document("$match", 
			    new Document("userid", Username)), 
			    new Document("$group", 
			    new Document("_id", 
			    new Document("userid", "$userid")
			                .append("day", 
			    new Document("$dateToString", 
			    new Document("format", "%Y-%m-%d")
			                        .append("date", "$createdate")))
			                .append("totalDayHour", 
			    new Document("$sum", 
			    new Document("$subtract", Arrays.asList("$endtime", "$startTime"))))
			                .append("month", 
			    new Document("$dateToString", 
			    new Document("format", "%Y-%m")
			                        .append("date", "$createdate")))
			                .append("totalMonthHours", 
			    new Document("$sum", 
			    new Document("$subtract", Arrays.asList("$endtime", "$startTime"))))
			                .append("year", 
			    new Document("$dateToString", 
			    new Document("format", "%Y")
			                        .append("date", "$createdate"))))), 
			    new Document("$group", 
			    new Document("_id", 
			    new Document("userid", "$_id.userid")
			                .append("month", "$_id.month")
			                .append("year", "$_id.year"))
			            .append("month", 
			    new Document("$push", 
			    new Document("day", "$_id.day")
			                    .append("totalDayHours", "$_id.totalDayHours")))
			            .append("totalMonthHours", 
			    new Document("$sum", "$_id.totalDayHour"))), 
			    new Document("$group", 
			    new Document("_id", 
			    new Document("userid", "$_id.userid")
			                .append("year", "$_id.year"))
			            .append("year", 
			    new Document("$push", 
			    new Document("month", "$_id.month")
			                    .append("days", "$month")
			                    .append("totalMonthHours", "$totalMonthHours")))
			            .append("totalYearHours", 
			    new Document("$sum", "$totalMonthHours"))), 
			    new Document("$group", 
			    new Document("_id", "$_id.userid")
			            .append("user", 
			    new Document("$push", 
			    new Document("year", "$_id.year")
			                    .append("months", "$year")
			                    .append("totalYearHours", "$totalYearHours")))
			            .append("totalUserHours", 
			    new Document("$sum", "$totalYearHours")))));
		result.forEach(c->search.add(converter.read(Productvity.class, c)));
		return search;
		
	}
	
}
