package com.example.cinema_booking_system.controller;

import com.example.cinema_booking_system.entity.TicketPrice;
import com.example.cinema_booking_system.service.TicketPriceService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ticket-prices")
@RequiredArgsConstructor
public class TicketPriceController {

    private final TicketPriceService ticketPriceService;

    @GetMapping
    public List<TicketPrice> getAllTicketPrices() {
        return ticketPriceService.getAllTicketPrices();
    }

    @PostMapping
    public TicketPrice createTicketPrice(@RequestBody TicketPrice ticketPrice) {
        return ticketPriceService.createTicketPrice(ticketPrice);
    }

    @GetMapping("/{id}")
    public TicketPrice getTicketPriceById(@PathVariable Long id) {
        return ticketPriceService.getTicketPriceById(id);
    }

    @PutMapping("/{id}")
    public TicketPrice updateTicketPrice(
            @PathVariable Long id,
            @RequestBody TicketPrice ticketPrice
    ) {
        return ticketPriceService.updateTicketPrice(id, ticketPrice);
    }

    @DeleteMapping("/{id}")
    public void deleteTicketPrice(@PathVariable Long id) {
        ticketPriceService.deleteTicketPrice(id);
    }
}