package com.example.demo.services;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import com.example.demo.controller.Addresponse;
import com.example.demo.model.Product;

public class ProductServices {
	static HashMap<Integer, Product>productMap;
	
	public ProductServices()
	{
		productMap=new HashMap<Integer, Product>();
		Product pro=new Product(1, "Rajkumar", "president", "12-10-2022");
		
		Product pro1=new Product(2, "mahesh", "clerk", "12-10-2020");
		
		Product pro2=new Product(3, "Rajkumar", "Principle", "12-10-2016");
		
		Product pro3=new Product(4, "onkar", "president", "12-10-1220");
		
		productMap.put(1, pro);
		productMap.put(2,pro1);
		productMap.put(3,pro2);
		productMap.put(3, pro3);
		
	
		
		
		
		
		
	}
	
	public List AllProduct()
	{
		List <Product>prod=new ArrayList(productMap.values());
		return prod;
		
	}
	
	public Product getaProductById(int id)

	{
		Product prod=productMap.get(id);
		return prod;
		
	}
	public Product Addproduct(Product pro)
	{
		pro.setId(getmaxid());
		
		
		return pro;
		
	}
	public static int getmaxid()
	{
		int max=0;
		for(int id:productMap.keySet())
		{
			max=id;
			
		}
		return max+1;
		
	}
	public Product UpdateProduct(Product pro)
	{
		if(pro.getId()>0) {
		productMap.put(pro.getId(), pro);
		
		}
		return pro;
		
		
	}
	public Addresponse deleteProduct(int id)
	{
		productMap.remove(id);
		Addresponse res=new Addresponse();
		
		res.setId(id);
		res.setMsg("succesfully  deleted...");
		return res;
		
	}
	
		
	
}
