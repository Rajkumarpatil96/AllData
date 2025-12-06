package com.Oneable.fetch.service;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Oneable.fetch.Repository.ProductvityRepository;
import com.Oneable.fetch.entity.Productvity;
@Service
public class Service2 {
	@Autowired
	ProductvityRepository productvityRepository;
	@Autowired
	ServiceDao serviceDao;
	
	public Productvity Addemployee(Productvity productvity)
	{ 	productvity.setCreatedate(new Date());
		return productvityRepository.save(productvity);
		
	}
	public Productvity getemployeebyname(String Name)
	{	 
		return productvityRepository.findById(Name).get();
		
	}
	public List<Productvity>getall(){
		return productvityRepository.findAll();
		
	}
	public List<Productvity>getuser(String name)
	{
		return serviceDao.getemployee(name);
		
	}

}
