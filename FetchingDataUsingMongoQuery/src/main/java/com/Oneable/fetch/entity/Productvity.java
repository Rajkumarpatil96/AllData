package com.Oneable.fetch.entity;

import java.util.Date;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@Document(collection = "Dummydata")
public class Productvity {
	
	private String userid;
	private long startTime;
	private long endtime;
	private List<Year>year;
	private Date createdate;
}
