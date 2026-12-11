package com.telusko.ticketWebApp.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import com.telusko.ticketWebApp.model.Passenger;
import com.telusko.ticketWebApp.model.Ticket;

@Service
public class ITicketImp implements ITicket {

	// repo is doesn't require because here I am not going to store data into data base , I am calling Api's from this class
	
	private String url = "http://localhost:8585/TicketBookingApp/Ticket-Booking-App/get-ticket/{ticketNumber}";
	private String url2 = "http://localhost:8585/TicketBookingApp/Ticket-Booking-App/register-passenger";
	
	@Override
	public Integer registerPassenger(Passenger passenger) {
		
		//restTemplate , web client  // When we want to communicate  b/w one backend application and another backend application RestTemplate And Web Client comes into picture.
//		
//		RestTemplate restTemplate = new RestTemplate();   // RestTemplate : supports only synchronous communication
//		
//		ResponseEntity<Integer> response = restTemplate.postForEntity(url2, passenger, Integer.class);
//		
//		Integer ticketNumber = response.getBody();
//		
//		return ticketNumber;
		
		WebClient webClient = WebClient.create();   // WebClient : supports both synchronous and asynchronous communication.
		Integer ticketNumber = webClient.post()
		.uri(url2)
		.bodyValue(passenger)
		.retrieve()
		.bodyToMono(Integer.class)
		.block();   //synchronous  if subscribe() -> Asynchronous

		return ticketNumber; 
	}
	
	
	public Ticket getFullTicket(Integer ticketNumber){
		
		
//		RestTemplate restTemplate = new RestTemplate();   // RestTemplate : supports only synchronous communication
//         
//		 ResponseEntity<Ticket>  response = restTemplate.getForEntity(url,Ticket.class ,ticketNumber );
//		 
//		Ticket ticket =  response.getBody();
//		
//		return  ticket;
		
		WebClient webClient = WebClient.create();
		
		Ticket ticket = webClient.get()
				.uri(url, ticketNumber)
				.retrieve()
				.bodyToMono(Ticket.class)
				.block();
		return ticket ;
		
		
	}
}
