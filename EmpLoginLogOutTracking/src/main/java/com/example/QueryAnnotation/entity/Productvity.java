package com.example.QueryAnnotation.entity;


import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "Product")
public class Productvity {

	@Id
	ObjectId id;
	
	private String uuid;
	private String startTime;
	private String endTime;
	private String duration;

	public ObjectId getId() {
		return id;
	}

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
	}

	public String getStartTime() {
		return startTime;
	}

	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}

	public String getEndTime() {
		return endTime;
	}

	public void setEndTime(String endTime) {
		this.endTime = endTime;
	}

	public String getDuration() {
		return duration;
	}

	public void setDuration(String duration) {
		this.duration = duration;
	}

	public void setId(ObjectId id) {
		this.id = id;
	}

	@Override
	public String toString() {
		return "Productvity [ObjectId="+id+" ,uuid=" + uuid + ", startTime=" + startTime + ", endTime=" + endTime
				+ ", duration=" + duration + "]";
	}

}
