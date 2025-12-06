package com.nexwave.track.controller;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.nexwave.track.Repository.ApplicationRepository;
import com.nexwave.track.Repository.UsersRepository;
import com.nexwave.track.entity.Application;
import com.nexwave.track.service.UserService;

@RestController
public class ApplicationController {
	@Autowired
	ApplicationRepository applicationRepository;
	//UsersRepository usersRepository;
	Application application;
	@Autowired
	UserService service;

	@PostMapping("/app/{id}")
	public void createapp(@RequestBody Application app, @PathVariable("id") int  id) {
		app.setStartdate(new Date());
		service.loginApp(app, id);
		System.out.println(id);
		//return service.loginApp(app, id);
		

	}

	@PutMapping("/put/{name}")
	public Application updateapp(@RequestBody Application app, @PathVariable String name) {
		Application exapp = applicationRepository.findbyname(name);
		// exapp.setStartdate();
		exapp.setEndDate(new Date());
		
		return service.Appupdate(exapp);

	}
}
