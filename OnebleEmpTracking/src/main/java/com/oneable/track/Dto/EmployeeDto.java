package com.oneable.track.Dto;

import java.util.Date;

import org.springframework.data.mongodb.core.mapping.Field;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class EmployeeDto {

	private int id;
	
	private String userName;
	
	private Date starttime;
	
	private Date endtime;
	
	private long duration;
	
}
