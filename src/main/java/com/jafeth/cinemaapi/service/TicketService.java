package com.jafeth.cinemaapi.service;

import com.jafeth.cinemaapi.entity.Screening;
import com.jafeth.cinemaapi.entity.Ticket;
import com.jafeth.cinemaapi.exception.ResourceNotFoundException;
import com.jafeth.cinemaapi.repository.CustomerRepository;
import com.jafeth.cinemaapi.repository.ScreeningRepository;
import com.jafeth.cinemaapi.repository.TicketRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketService {

    private static final Logger logger = LoggerFactory.getLogger(TicketService.class);

    private final TicketRepository ticketRepository;
    private final CustomerRepository customerRepository;
    private final ScreeningRepository screeningRepository;

    // constructror injection
    public TicketService(TicketRepository ticketRepository,
                         CustomerRepository customerRepository,
                         ScreeningRepository screeningRepository) {
        this.ticketRepository = ticketRepository;
        this.customerRepository = customerRepository;
        this.screeningRepository = screeningRepository;
    }
    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }

    public List<Ticket> getTicketsByCustomerId(Long customerId) {
        return ticketRepository.findByCustomerId(customerId);
    }

    //skapa ticket
    public Ticket createTicket(Ticket ticket) {
        if (!customerRepository.existsById(ticket.getCustomerId())) {
            throw new ResourceNotFoundException("Customer not found with id " + ticket.getCustomerId());
        }

        Screening screening = screeningRepository.findById(ticket.getScreeningId())
                .orElseThrow(() -> new ResourceNotFoundException("Screening not found with id " + ticket.getScreeningId()));

        ticket.setPriceSek(screening.getTicketPriceSek());
        Ticket saved = ticketRepository.save(ticket);
        logger.info("user/admin created ticket {}", saved.getId());
        return saved;
    }

    public Ticket getTicketById(Long ticketId) {
        return ticketRepository.findById(ticketId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Ticket not found"));
    }
    //radera ticket
    public void deleteTicket(Long ticketId) {
        Ticket ticket = getTicketById(ticketId);
        ticketRepository.delete(ticket);
    }
}