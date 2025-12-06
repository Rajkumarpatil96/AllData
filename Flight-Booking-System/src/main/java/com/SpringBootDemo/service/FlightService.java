package com.SpringBootDemo.service;

import java.util.List;

import com.SpringBootDemo.entity.Flight;

public interface FlightService {
	Flight addFlight(Flight flight);
	List<Flight> searchFlight(String source,String Destination);
	Flight updateFlight(Flight flight);
	Flight findbyFlightNumber(String number);
}
