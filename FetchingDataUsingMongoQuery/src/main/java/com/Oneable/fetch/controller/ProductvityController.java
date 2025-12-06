package com.Oneable.fetch.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.Oneable.fetch.entity.Productvity;
import com.Oneable.fetch.service.ProductvityService1;
import com.Oneable.fetch.service.Service2;
import com.Oneable.fetch.service.ServiceDao;
@RestController
public class ProductvityController {
	@Autowired
	Service2 service2;
	@Autowired
	ProductvityService1 productvityService1;
@GetMapping("/findall")
	public List<Productvity> allData()
	{
		return service2.getall();
		
	}
@GetMapping("/getuserid/{name}")
public Productvity getDataByUserid(@PathVariable("name") String userid)
{
	return service2.getemployeebyname(userid);
	
}
@PostMapping("/addEmployee")
public Productvity addEmployee(@RequestBody Productvity productvity)
{
	return service2.Addemployee(productvity);
	
}
@GetMapping("/getemployee/{name}")
public List<Productvity> getOneemployee(@PathVariable("name")String name)
{
	return productvityService1.getemployee(name);
	
}

}
