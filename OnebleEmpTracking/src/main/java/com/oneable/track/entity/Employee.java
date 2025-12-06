package com.oneable.track.entity;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Setter
@Getter
@NoArgsConstructor

@Document(collection = "employee")
public class Employee {
	@Id
	private int id;
	@Field(name="User_Name")
	private String userName;
	@Field(name="System_Start_Time")
	private List<LocalDateTime> starttime;
	@Field(name="System_End_Time")
	private List<LocalDateTime> endtime;
	@Field(name="Duration")
	private long duration;
	@Field(name="Message")
	private String message;
	
}
