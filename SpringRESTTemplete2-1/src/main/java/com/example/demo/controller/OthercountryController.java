package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpMethod;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.example.demo.model.Country;

@RestController
public class OthercountryController {
	

	//@Autowired

	private RestTemplate restTemplate=new RestTemplate();

	static final String Country_URL_MS = "http://localhost:8082/";

	@GetMapping("/find/{id}")

	public String fetchStudent(@PathVariable int id) {
		Country country = restTemplate.exchange(Country_URL_MS + "all/" + id, HttpMethod.GET, null, Country.class)
				.getBody();
		System.out.println("Student from Student Report Project :" + country);

		// return restTemplate.exchange(STUDENT_URL_MS+"all/"+roll,
		// HttpMethod.GET,null,String.class).getBody();

		return restTemplate.getForObject(Country_URL_MS + "all/" + id, String.class);

	}

	@GetMapping("/find")

	public String fetchStudents() {

		return restTemplate.exchange(Country_URL_MS + "all", HttpMethod.GET, null, String.class).getBody();

	}

	// http://localhost:8081/all/110

	@PostMapping("/addStudent")

	public String addStudent(@RequestBody Country country) {
		return restTemplate.postForObject(Country_URL_MS + "add", country, String.class);

	}

}
