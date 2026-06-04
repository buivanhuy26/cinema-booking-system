package com.example.cinema_booking_system.service;

import com.example.cinema_booking_system.entity.Ticket;
import com.example.cinema_booking_system.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.cinema_booking_system.dto.TicketDto;
import com.example.cinema_booking_system.mapper.TicketMapper;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TicketService {

    private final TicketRepository ticketRepository;

    public List<TicketDto> getAllTickets() {

        return ticketRepository.findAll()
                .stream()
                .map(TicketMapper::toDto)
                .toList();
    }

    public Ticket createTicket(Ticket ticket) {
        return ticketRepository.save(ticket);
    }

    public Ticket getTicketById(Long id) {
        return ticketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));
    }

    public Ticket updateTicket(Long id, Ticket updatedTicket) {

        Ticket existingTicket = ticketRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));

        existingTicket.setTicketCode(updatedTicket.getTicketCode());
        existingTicket.setQrCode(updatedTicket.getQrCode());
        existingTicket.setPrice(updatedTicket.getPrice());
        existingTicket.setCustomerType(updatedTicket.getCustomerType());
        existingTicket.setStatus(updatedTicket.getStatus());
        existingTicket.setBooking(updatedTicket.getBooking());
        existingTicket.setShowtimeSeat(updatedTicket.getShowtimeSeat());
        existingTicket.setTicketPrice(updatedTicket.getTicketPrice());

        return ticketRepository.save(existingTicket);
    }

    public void deleteTicket(Long id) {
        ticketRepository.deleteById(id);
    }
}