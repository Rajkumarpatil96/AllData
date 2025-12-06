package com.SpringBootDemo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.SpringBootDemo.entity.Flight;
import com.SpringBootDemo.service.FlightService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/flights")
public class FlightController {
	@Autowired
	private FlightService flightService;

	@PostMapping("/addflights")
	public ResponseEntity<?> addFlight(@Valid @RequestBody Flight flight) {
		return ResponseEntity.status(HttpStatus.CREATED).body(flightService.addFlight(flight));
	}

	@GetMapping("/search")
	public ResponseEntity<List<Flight>> searchFlight(@RequestParam("source") String source, @RequestParam("destination") String destination) {
		List<Flight> flights = flightService.searchFlight(source, destination);
		return ResponseEntity.status(HttpStatus.OK).body(flights);
	}
	@GetMapping("/{number}")
	public ResponseEntity<?>searchFlightByNumber(@PathVariable("number") String number){
		return ResponseEntity.status(HttpStatus.OK).body(flightService.findbyFlightNumber(number));
		
	}
}
