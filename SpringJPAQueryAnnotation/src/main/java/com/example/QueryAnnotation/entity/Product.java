package com.example.QueryAnnotation.entity;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="products")
public class Product {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
private int id;
	@Column(name="Name")
private String name;
	@Column(name="Description")
private String description;
	@Column(name="Date")
private Date date;
	@Column(name="Price")
private double price;
private int stock_of_units;
public Product(int id, String name, String description, Date date, double price, int stock_of_units) {
	super();
	this.id = id;
	this.name = name;
	this.description = description;
	this.date = date;
	this.price = price;
	this.stock_of_units = stock_of_units;
}
public Product() {}
@Override
public String toString() {
	return "Product [id=" + id + ", name=" + name + ", description=" + description + ", date=" + date + ", price="
			+ price + ", stock_of_units=" + stock_of_units + "]";
}

}
