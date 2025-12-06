package com.example.QueryAnnotation.service.impl;

import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.QueryAnnotation.Repository.ProductvityRepository;
import com.example.QueryAnnotation.entity.Productvity;
import com.example.QueryAnnotation.service.iface.ProductvityServiceIface;
import com.example.QueryAnnotation.util.AppUtil;

@Service
public class ProductvityServiceImpl implements ProductvityServiceIface{

	@Autowired
	ProductvityRepository productvityRepository;

	@Override
	public Productvity saveProduct(Productvity productvity,String t1) {
		try {
			Productvity productvity2 = new Productvity();
			productvity2.setUuid(productvity.getUuid());
			productvity2.setStartTime(t1);
			TimeUnit.MINUTES.sleep(1);
			System.out.println("after 10 sec");
			String t2 =AppUtil.getTimeStamp();
			productvity2.setEndTime(t2);
			String totalTime = AppUtil.getTotalTime(t1, t2);
			
			System.out.println("totalTime :: " +totalTime);
			productvity2.setDuration(totalTime);
			return productvityRepository.save(productvity2);
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	
		
		
		
	}

	
	@Override
	public Productvity getProduct(String id) {
		
		return productvityRepository.findById(id).get();
		
	}

	
	
	
	
}
