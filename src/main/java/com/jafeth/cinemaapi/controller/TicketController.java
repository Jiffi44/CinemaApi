package com.jafeth.cinemaapi.controller;

import org.springframework.http.ResponseEntity;
import com.jafeth.cinemaapi.entity.Ticket;
import com.jafeth.cinemaapi.service.TicketService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tickets")
public class TicketController {

    // service so hanterar logik för tickets
    private final TicketService ticketService;

    // konstruktor injection av ticketservice
    public TicketController(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    //hämtar alla tickets
    @GetMapping
    public List<Ticket> getAllTickets() {
        return ticketService.getAllTickets();
    }

    //skapar ny ticket
    @PostMapping
    public Ticket createTicket(@RequestBody Ticket ticket) {
        return ticketService.createTicket(ticket);
    }
    @GetMapping("/{ticketId}")
    public Ticket getTicketById(@PathVariable Long ticketId) {
        return ticketService.getTicketById(ticketId);
    }
    @DeleteMapping("/{ticketId}")
    public ResponseEntity<Void> deleteTicket(@PathVariable Long ticketId) {
        ticketService.deleteTicket(ticketId);
        return ResponseEntity.noContent().build();
    }
}