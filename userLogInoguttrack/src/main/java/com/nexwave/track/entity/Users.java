package com.nexwave.track.entity;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.transaction.annotation.Transactional;

@Document(collection = "users")
public class Users {
@Id
int id;
private String username;

List<Application> application;
private Date starttime;
private Date endtime;
private long duration;
public long getDuration() {
	return duration;
}
public void setDuration(long duration) {
	this.duration = duration;
}
public int getId() {
	return id;
}
public void setId(int id) {
	this.id = id;
}
public String getUsername() {
	return username;
}
public void setUsername(String username) {
	username = username;
}
public List<Application> getApplication() {
	return application;
}
public void setApplication(List<Application> application) {
	this.application = application;
}
public Date getStarttime() {
	return starttime;
}
public void setStarttime(Date starttime) {
	this.starttime = starttime;
}
public Date getEndtime() {
	return endtime;
}
public void setEndtime(Date endtime) {
	this.endtime = endtime;
}





}