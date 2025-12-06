package com.example.demo.model;




public class Country {

	private int id;
	
	private String countryName;
	
	private String countryCapital;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getCountryname() {
		return countryName;
	}

	public void setCountryname(String countryname) {
		
		countryName = countryname;
	}

	public String getCountrycapital() {
		return countryCapital;
	}

	public void setCountrycapital(String countrycapital) {
		countryCapital = countrycapital;
	}

	@Override
	public String toString() {
		return "Country [id=" + id + ", Countryname=" + countryName + ", Countrycapital=" + countryCapital + "]";
	}

}
