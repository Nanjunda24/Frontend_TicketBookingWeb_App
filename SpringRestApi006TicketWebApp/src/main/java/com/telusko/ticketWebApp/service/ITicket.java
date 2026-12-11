package com.telusko.ticketWebApp.service;

import com.telusko.ticketWebApp.model.Passenger;
import com.telusko.ticketWebApp.model.Ticket;

public interface ITicket {
     
	public Integer registerPassenger(Passenger passenger);
	
	public Ticket getFullTicket(Integer ticketNumber);
}
