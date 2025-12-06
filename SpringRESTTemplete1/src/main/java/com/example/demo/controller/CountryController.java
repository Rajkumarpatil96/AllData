package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Country;
import com.example.demo.service.CountryService;

@RestController
public class CountryController {
	@Autowired
	private CountryService countryService;

	@RequestMapping("/home")
	public String home(
			) {
		return "This is my home page";
	}
	
	
	@RequestMapping("/all")
	
	public List<Country> getAllCountry() {
		return countryService.getallcountry();

	}

	@GetMapping("/all/{id}")
	public Country getCountrybyId(@PathVariable int id) {
		return countryService.getcountryById(id);

	}

	@PostMapping("/add")
	public String AddCountry(@RequestBody Country country) {
		return countryService.AddCountry(country);

	}

	@PostMapping("/bulkadd")
	public String AddCountries(@RequestBody List<Country> country) {
		return countryService.addcountrys(country);
	}

	@PutMapping("/update")
	public String updatecountry(@RequestBody Country country) {
		return countryService.updateCountry(country);
	}

	@DeleteMapping("/delete")
	public String deletecountry(int id) {
		return countryService.deleteCountry(id);
	}
}
