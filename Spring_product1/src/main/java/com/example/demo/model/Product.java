package com.example.demo.model;

public class Product {
	int id;
	String auther;
	String Title;
	String Date;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getAuther() {
		return auther;
	}

	public void setAuther(String auther) {
		this.auther = auther;
	}

	public String getTitle() {
		return Title;
	}

	public void setTitle(String title) {
		Title = title;
	}

	public String getDate() {
		return Date;
	}

	public void setDate(String date) {
		Date = date;
	}

	public Product(int id, String auther, String title, String date) {
		super();
		this.id = id;
		this.auther = auther;
		Title = title;
		Date = date;
	}
}
