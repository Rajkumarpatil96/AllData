package com.User.Registration.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.User.Registration.dto.UserRegistrationDto;
import com.User.Registration.entity.UserRegistration;
import com.User.Registration.service.UserRegistrationIface;
import com.User.Registration.service.UserRegistrationImpl;
import com.User.Registration.util.ApiResponse;

@RestController
public class UserRegistrationController {
	@Autowired
	UserRegistrationIface userRegistrationIface;
	@Autowired
	UserRegistrationImpl  registrationImpl;
	
	@PostMapping("/api/register/user")
public ApiResponse userRegister(@RequestBody UserRegistrationDto userRegistrationDto)
{
	return userRegistrationIface.registerUser(userRegistrationDto);
	
}
	@PutMapping("/api/update/user")
	public ApiResponse updateUser(@RequestBody UserRegistrationDto userRegistrationDto)
	{
		return userRegistrationIface.updateUser(userRegistrationDto);
		
	}
	@DeleteMapping("/api/user/delete/{id}")
	public ApiResponse userDelete(@PathVariable int id)
	{
		return userRegistrationIface.deleteUserById(id);
		
	}
	@GetMapping("/api/user/get/{id}")
	public ApiResponse getUserById(@PathVariable int id)
	{
		return userRegistrationIface.getUserById(id);
	}
	@GetMapping("/api/get/{userid}")
	public ApiResponse findUserByUserId(@PathVariable("userid") String userid)
	{
		return registrationImpl.findByuserId(userid);
		
	}
}
