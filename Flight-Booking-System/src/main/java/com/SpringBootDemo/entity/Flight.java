package com.SpringBootDemo.entity;

import java.time.LocalDateTime;



import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Flight {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	
	@NotBlank(message = "flight number is required")
	@Column(name = "Flight_Number")
	private String flightNumber;
	
	@NotBlank(message = "airline name cannot be blank")
	@Column(name = "AirLine")
	private String airLine;
	
	@NotBlank(message = "source city is required")
	@Column(name = "Source")
	private String source;
	
	@NotBlank(message = "destination city is required")
	@Column(name = "Destination")
	private String destination;
	
	@Future(message = "departure time must be in the future")
	@JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
	@Column(name = "DepartureTime")
	private LocalDateTime departureTime;
	
	@Future(message = "Arrival time must be in the future")
	@JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
	@Column(name = "ArrivalTime")
	private LocalDateTime arrivalTime;
	
	@NotNull(message = "price is required")
	@Positive(message = "price must be positive")
	@Column(name = "Price")
	private double price;
	
	@PositiveOrZero(message = "Available seats cannot be negative")
    private int availableSeats;
}
