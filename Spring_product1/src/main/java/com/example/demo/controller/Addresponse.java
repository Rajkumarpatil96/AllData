package com.example.demo.controller;

public class Addresponse {

	int id;
	String msg;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}

	@Override
	public String toString() {
		return "Addresponse [id=" + id + ", msg=" + msg + "]";
	}
}
