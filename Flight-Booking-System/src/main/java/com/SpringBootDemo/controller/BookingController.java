package com.SpringBootDemo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties.Http;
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

import com.SpringBootDemo.entity.Booking;
import com.SpringBootDemo.entity.Passenger;
import com.SpringBootDemo.service.BookingService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/bookflight")
public class BookingController {

@Autowired
private BookingService bookingService;

@PostMapping("/{flightId}")
public ResponseEntity<?> addBooking(@PathVariable("flightId") Long flightId,@Valid@RequestBody Passenger passenger){
	try {
		Booking booking = bookingService.bookFlight(flightId, passenger);
		return ResponseEntity.status(HttpStatus.CREATED).body(booking);
	}
	catch (Exception e) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
	}
	
	
}
//@GetMapping("/{username}")
//public ResponseEntity<?> getUserBooking(@PathVariable String username){
//	List<Booking> bookings = bookingService.getBooking(username);
//	return ResponseEntity.status(HttpStatus.OK).body(bookings);
//	
//}
@GetMapping("/getBookingByPassengerId/{id}")
public ResponseEntity<List<Booking>> getUserBookingByPassengerId(@PathVariable("id") Long id) {
	List<Booking> bookings = bookingService.getBookingByPassengerId(id);
	return ResponseEntity.status(HttpStatus.OK).body(bookings);
	
}
}
