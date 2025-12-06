package com.Oneable.fetch.entity;

import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Setter
@Getter
@NoArgsConstructor
public class Month {

	private long totalHoursPerMonth;
	private List<Day> days;
	private String month;
}
