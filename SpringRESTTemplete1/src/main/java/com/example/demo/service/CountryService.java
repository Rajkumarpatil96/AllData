package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Repository.CountryRepository;
import com.example.demo.model.Country;

@Service
public class CountryService {
	@Autowired
	CountryRepository countryRepository;

	public List<Country> getallcountry() {
		return countryRepository.findAll();

	}

	public Country getcountryById(int id) {
		return countryRepository.findById(id).get();

	}

	public String AddCountry(Country country) {
		countryRepository.save(country);
		return " Added country in database succesfully " + country.getId();

	}

	public String addcountrys(List<Country> country) {
		countryRepository.saveAll(country);
		return "Added all countries in database Successfully";

	}

	public String updateCountry(Country country) {
		countryRepository.save(country);
		return "Country updated Succesfully " + country.getId();

	}

	public String deleteCountry(int id) {
		Country country = countryRepository.getById(id);
		countryRepository.delete(country);
		return "Country deleted by given id :" + id;
	}

}
