package com.example.cinema_booking_system.service;

import com.example.cinema_booking_system.entity.TicketPrice;
import com.example.cinema_booking_system.repository.TicketPriceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TicketPriceService {
    private final TicketPriceRepository ticketPriceRepository;

    public List<TicketPrice> getAllTicketPrices(){
        return ticketPriceRepository.findAll();
    }

    public TicketPrice createTicketPrice(TicketPrice ticketPrice){
        return ticketPriceRepository.save(ticketPrice);
    }


    public TicketPrice getTicketPriceById(Long id) {
        return ticketPriceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("TicketPrice not found"));
    }


    public TicketPrice updateTicketPrice(Long id, TicketPrice updatedTicketPrice) {
        TicketPrice existingTicketPrice = ticketPriceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("TicketPrice not found"));

        existingTicketPrice.setSeatType(updatedTicketPrice.getSeatType());
        existingTicketPrice.setFormatType(updatedTicketPrice.getFormatType());
        existingTicketPrice.setCustomerType(updatedTicketPrice.getCustomerType());
        existingTicketPrice.setDayType(updatedTicketPrice.getDayType());
        existingTicketPrice.setTimeSlot(updatedTicketPrice.getTimeSlot());
        existingTicketPrice.setPrice(updatedTicketPrice.getPrice());
        existingTicketPrice.setStatus(updatedTicketPrice.getStatus());

        return ticketPriceRepository.save(existingTicketPrice);
    }

    public void deleteTicketPrice(Long id) {
        ticketPriceRepository.deleteById(id);
    }
}

