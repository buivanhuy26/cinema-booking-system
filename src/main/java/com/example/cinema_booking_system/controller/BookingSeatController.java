package com.example.cinema_booking_system.controller;

import com.example.cinema_booking_system.entity.BookingSeat;
import com.example.cinema_booking_system.service.BookingSeatService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/booking-seats")
@RequiredArgsConstructor
public class BookingSeatController {

    private final BookingSeatService bookingSeatService;

    @GetMapping
    public List<BookingSeat> getAllBookingSeats() {
        return bookingSeatService.getAllBookingSeats();
    }

    @PostMapping
    public BookingSeat createBookingSeat(@RequestBody BookingSeat bookingSeat) {
        return bookingSeatService.createBookingSeat(bookingSeat);
    }

    @GetMapping("/{id}")
    public BookingSeat getBookingSeatById(@PathVariable Long id) {
        return bookingSeatService.getBookingSeatById(id);
    }

    @PutMapping("/{id}")
    public BookingSeat updateBookingSeat(@PathVariable Long id, @RequestBody BookingSeat bookingSeat) {
        return bookingSeatService.updateBookingSeat(id, bookingSeat);
    }

    @DeleteMapping("/{id}")
    public void deleteBookingSeat(@PathVariable Long id) {
        bookingSeatService.deleteBookingSeat(id);
    }
}