package com.example.QueryAnnotation.service.iface;

import com.example.QueryAnnotation.entity.Productvity;

public interface ProductvityServiceIface {
	
	
	public Productvity saveProduct(Productvity productvity,String t1);
	public Productvity getProduct(String id);

}
