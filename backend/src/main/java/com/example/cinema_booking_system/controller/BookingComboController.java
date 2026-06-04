package com.example.cinema_booking_system.controller;

import com.example.cinema_booking_system.entity.BookingCombo;
import com.example.cinema_booking_system.service.BookingComboService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/booking-combos")
@RequiredArgsConstructor
public class BookingComboController {

    private final BookingComboService bookingComboService;

    @GetMapping
    public List<BookingCombo> getAllBookingCombos() {
        return bookingComboService.getAllBookingCombos();
    }

    @PostMapping
    public BookingCombo createBookingCombo(@RequestBody BookingCombo bookingCombo) {
        return bookingComboService.createBookingCombo(bookingCombo);
    }

    @GetMapping("/{id}")
    public BookingCombo getBookingComboById(@PathVariable Long id) {
        return bookingComboService.getBookingComboById(id);
    }

    @PutMapping("/{id}")
    public BookingCombo updateBookingCombo(
            @PathVariable Long id,
            @RequestBody BookingCombo bookingCombo
    ) {
        return bookingComboService.updateBookingCombo(id, bookingCombo);
    }

    @DeleteMapping("/{id}")
    public void deleteBookingCombo(@PathVariable Long id) {
        bookingComboService.deleteBookingCombo(id);
    }
}