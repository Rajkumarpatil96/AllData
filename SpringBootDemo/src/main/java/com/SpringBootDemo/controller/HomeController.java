package com.SpringBootDemo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.SpringBootDemo.model.User;

//@Controller
//@ResponseBody
@RestController
public class HomeController {

	@RequestMapping("/")
	public User getUser() {
		User user =new User();
		user.setId("1");
		user.setName("Raj");
		user.setEmailId("rajpatil12@gmail.com");
		return user;
	}
	@PostMapping("/AddUser")
	public User AddUser(@RequestBody User user) {
		User user1=new User();
		user1.setId(user.getId());
		user1.setName(user.getName());
		user1.setEmailId(user.getEmailId());
		return user1;
	}
	@GetMapping("/{id}")
	public String pathvariable(@PathVariable String id) {
		
		return "The path variable is "+id ;
		
	}
	@GetMapping("/RequestParam")
	public String requestParam(@RequestParam String name,@RequestParam(name="email",required =false,defaultValue = "") String emailId) {
		return "name is equals to "+name +" and email id : "+emailId;
	}
}
