package com.SpringBootDemo.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.SpringBootDemo.entity.Flight;
import com.SpringBootDemo.repository.FlightRepository;
import com.SpringBootDemo.service.FlightService;


@Service
public class FlightServiceImpl implements FlightService  {
	
	@Autowired
	private FlightRepository flightRepository;
	
	@Override
	public Flight addFlight(Flight flight) {
		if(flight!=null) {
		Flight f = new Flight();
		f.setAirLine(flight.getAirLine());
		f.setArrivalTime(flight.getArrivalTime());
		f.setDepartureTime(flight.getDepartureTime());
		f.setDestination(flight.getDestination());
		f.setSource(flight.getSource());
		f.setFlightNumber(flight.getFlightNumber());
		f.setPrice(flight.getPrice());
		f.setAvailableSeats(flight.getAvailableSeats());
		
		Flight save = flightRepository.save(f);
		return save;
		
	}
		return null;
	}

	@Override
	public List<Flight> searchFlight(String source, String Destination) {
		List<Flight> flight = flightRepository.findBySourceAndDestination(source, Destination);
		return flight;
		
	}

	@Override
	public Flight updateFlight(Flight flight) {
		Flight existingFlight = flightRepository.findByflightNumber(flight.getFlightNumber());
		if(existingFlight!= null) {
			existingFlight.setAirLine(flight!=null?flight.getAirLine():existingFlight.getAirLine());
			existingFlight.setArrivalTime(flight.getArrivalTime()!=null?flight.getArrivalTime():existingFlight.getArrivalTime());
			existingFlight.setDepartureTime(flight.getDepartureTime()!=null?flight.getDepartureTime():existingFlight.getDepartureTime());
			existingFlight.setDestination(flight.getDestination()!=null?flight.getDestination():existingFlight.getDestination());
			existingFlight.setSource(flight.getSource()!=null?flight.getSource():existingFlight.getSource());
			existingFlight.setPrice(flight.getPrice()!= 0 ?flight.getPrice():existingFlight.getPrice());
			
		return 	flightRepository.save(existingFlight);
		}
		return null;
	}

	@Override
	public Flight findbyFlightNumber(String number) {
		Flight flight = flightRepository.findByflightNumber(number);
		return flight;
	}

}
