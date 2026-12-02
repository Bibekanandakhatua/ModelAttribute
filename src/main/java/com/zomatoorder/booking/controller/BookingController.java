package com.zomatoorder.booking.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.zomatoorder.booking.Booking;

@Controller
public class BookingController {
	
	@PostMapping("bookingstatus")
	@ResponseBody
	public String checkBooking(@ModelAttribute Booking booking) {
		
		System.out.println("ticketId: "+booking.getTicketId());
		System.out.println("passengerName: "+booking.getPassengerName());
		System.out.println("source: "+booking.getSource());
		System.out.println("destination: "+booking.getDestination());
		System.out.println("journeyDate: "+booking.getJourneyDate());
		return "2345678";
		
	}

}
