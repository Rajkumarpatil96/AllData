package com.example.QueryAnnotation.controller;

import java.text.ParseException;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.QueryAnnotation.entity.Productvity;
import com.example.QueryAnnotation.service.iface.ProductvityServiceIface;
import com.example.QueryAnnotation.util.AppUtil;

@RestController
public class ProductController {

	@Autowired
	ProductvityServiceIface productvityServiceIface;

	@PostMapping("/api/save/poduct")
	public Productvity saveProduct(@RequestBody Productvity productvity) throws ParseException {
		String t1 = AppUtil.getTimeStamp();
		return productvityServiceIface.saveProduct(productvity,t1);
		
	}
	@GetMapping("api/get/{id}")
	public Productvity getProduct(@PathVariable String id,Productvity productvity)
	{
		return productvityServiceIface.getProduct(id);
		
	}
}
