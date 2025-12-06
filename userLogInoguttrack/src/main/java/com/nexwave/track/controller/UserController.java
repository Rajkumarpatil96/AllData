package com.nexwave.track.controller;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.nexwave.track.entity.Application;
import com.nexwave.track.entity.Users;
import com.nexwave.track.service.UserService;
@RestController
public class UserController {
	@Autowired
	UserService userService;
	
	@PostMapping("/post")
	public Users createUser(@RequestBody Users user)
	{
		//application.setStartdate(new Date());
		return userService.createUser(user);
		
	}
	
	@GetMapping("/gets")
	public List<Users> getallusers()
	{
		return userService.getuser();
		
	}
	@PutMapping("/update/{id}")
	public Users updateUser(@RequestBody Users user,@PathVariable int id)
	{
		
	
		//SimpleDateFormat smpdate = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
		
		//Date time1 = smpdate.parse();
		
		//starttime=user.getStartdate();
		return 	userService.updateuser(user, id);
//		
	}
	@GetMapping("/gets/{id}")
	public Users getuserbyid(@PathVariable int id)
	{
		return userService.getbyId(id);
		
	}

}
