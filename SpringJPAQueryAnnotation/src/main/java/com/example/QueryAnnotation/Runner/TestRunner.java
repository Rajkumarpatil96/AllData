package com.example.QueryAnnotation.Runner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.example.QueryAnnotation.Repository.ProductRepository;
@Component
public class TestRunner implements CommandLineRunner {
	@Autowired
	ProductRepository productRepository;

	@Override
	public void run(String... args) throws Exception {
		System.out.println(productRepository.getproductByid(1));
		//===================================================================//
		System.out.println(productRepository.findProductByName("mangesh"));
		//======================================================================//
		productRepository.FindByNameOrDescription("Raj", "").forEach(System.out::println);
		//=============================================================================//
		System.out.println(productRepository.FindByNameAndDescription("mangesh", "dont know"));
		//=================================================================================//
		System.out.println(productRepository.maxsallary());
		//============================================================================//
		
	}

}
