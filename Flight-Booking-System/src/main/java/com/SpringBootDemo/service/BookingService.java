package com.SpringBootDemo.service;

import java.util.List;

import com.SpringBootDemo.entity.Booking;
import com.SpringBootDemo.entity.Passenger;

public interface BookingService {
Booking bookFlight(Long flightId,Passenger passenger);
//List<Booking> getBooking(String userName);

List <Booking> getBookingByPassengerId(Long id);
}
