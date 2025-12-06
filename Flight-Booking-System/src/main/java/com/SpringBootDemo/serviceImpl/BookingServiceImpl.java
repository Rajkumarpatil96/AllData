package com.SpringBootDemo.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import com.SpringBootDemo.entity.Booking;
import com.SpringBootDemo.entity.Flight;
import com.SpringBootDemo.entity.Passenger;
import com.SpringBootDemo.repository.BookingRepository;
import com.SpringBootDemo.repository.FlightRepository;
import com.SpringBootDemo.repository.PassengerRepository;
import com.SpringBootDemo.service.BookingService;
@Service
public class BookingServiceImpl implements BookingService{
	@Autowired
	private BookingRepository bookingRepository;
	
	@Autowired
	private FlightRepository flightRepository;
	
	@Autowired
	private PassengerRepository passengerRepository;

	@Override
	public Booking bookFlight( Long flightId,Passenger passanger) {
		if(passanger!=null && flightId!=null) {
			Flight flight = flightRepository.findById(flightId).orElseThrow(()->new RuntimeException("Flight not found"));
			
			if(flight.getAvailableSeats()<=0) {
				throw new RuntimeException("no seats available for this flight");
			}
			Passenger savedPassenger = null;
			if(passanger!=null) {
				savedPassenger = passengerRepository.save(passanger);
			}
			
			flight.setAvailableSeats(flight.getAvailableSeats() - 1);
			flightRepository.save(flight);
			
			Booking booking = new Booking();
			booking.setPassenger(savedPassenger);
			booking.setFlight(flight);
			booking.setStatus("CONFIRMED");
			return bookingRepository.save(booking);
		}
		return null;
		
	}

	@Override
	public List<Booking> getBookingByPassengerId(Long id) {
		List<Booking> booking = bookingRepository.findByPassengerId(id);
		if(booking ==null) {
			throw new RuntimeException("Booking is not found for this passengerId :"+id);
		}
		return booking;
		
		
	}

//	@Override
//	public List<Booking> getBooking(String userName) {
//		List<Booking> bookings = bookingRepository.find
//		return bookings;
//	}

}
