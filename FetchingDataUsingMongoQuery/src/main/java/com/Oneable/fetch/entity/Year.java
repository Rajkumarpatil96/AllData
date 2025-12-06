package com.Oneable.fetch.entity;

import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class Year {
	private long totalHoursPerYear;
	private List<Month>months;
	private String year;
}
