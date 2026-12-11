package com.telusko.ticketWebApp.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.telusko.ticketWebApp.model.Passenger;
import com.telusko.ticketWebApp.model.Ticket;
import com.telusko.ticketWebApp.service.ITicketImp;

@Controller
@RequestMapping("/telusko")
public class TicketController {

    @Autowired
    private ITicketImp service;

    @PostMapping("/book-ticket")
    public String bookTicket(@ModelAttribute Passenger passenger, Model model) {

        Integer ticketNumber = service.registerPassenger(passenger);

        model.addAttribute("ticketNumber", ticketNumber);

        return "index";
    }

    @GetMapping("/passenger-form")
    public String bookTicketForm(Model model) {

        model.addAttribute("passenger", new Passenger());

        return "index";
    }

    @GetMapping("/ticket-form")
    public String ticketForm(Model model) {

        model.addAttribute("passenger", new Passenger());

        return "ticket-form";
    }

    @GetMapping("/get-ticket")
    public String getTicket( @RequestParam("ticketNumber") Integer ticketNumber,Model model) {
        
    	try {
    		Ticket ticket = service.getFullTicket(ticketNumber);

            model.addAttribute("ticket", ticket);
    	}
    	catch (org.springframework.web.client.HttpClientErrorException.NotFound e) {

            model.addAttribute("ticket", null);
            model.addAttribute("requestedTicketNumber", ticketNumber);

        }
        

        return "ticket-info";
    }
}