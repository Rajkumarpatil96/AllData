package com.nexwave.track.entity;

import java.util.Date;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.transaction.annotation.Transactional;

@Document(collection="users")
public class Application {
	
	String applicationName;

private Date startdate;

private Date endDate;
private long duration;



public String getApplicationName() {
	return applicationName;
}

public void setApplicationName(String applicationName) {
	this.applicationName = applicationName;
}

public Date getStartdate() {
	return startdate;
}

public void setStartdate(Date startdate) {
	this.startdate = startdate;
}

public Date getEndDate() {
	return endDate;
}

public void setEndDate(Date endDate) {
	this.endDate = endDate;
}



public long getDuration() {
	return duration;
}

public void setDuration(long duration) {
	this.duration = duration;
}

public Application(String applicationName, Date startdate, Date endDate, long duration) {
	super();
	this.applicationName = applicationName;
	this.startdate = startdate;
	this.endDate = endDate;
	this.duration = duration;
}


	

	

}
