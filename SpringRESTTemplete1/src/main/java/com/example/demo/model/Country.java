
package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "country")
public class Country {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	@Column(name = "Country_name")
	private String countryName;
	@Column(name = "Country_capital")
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
		this.countryName = countryname;
	}

	public String getCountrycapital() {
		return countryCapital;
	}

	public void setCountrycapital(String countrycapital) {
		this.countryCapital = countrycapital;
	}

	@Override
	public String toString() {
		return "Country [id=" + id + ", Countryname=" + countryName + ", Countrycapital=" + countryCapital + "]";
	}

}
