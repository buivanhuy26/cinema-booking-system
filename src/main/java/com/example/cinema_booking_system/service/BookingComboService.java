package com.example.cinema_booking_system.service;

import com.example.cinema_booking_system.entity.BookingCombo;
import com.example.cinema_booking_system.repository.BookingComboRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingComboService {

    private final BookingComboRepository bookingComboRepository;

    public List<BookingCombo> getAllBookingCombos() {
        return bookingComboRepository.findAll();
    }

    public BookingCombo createBookingCombo(BookingCombo bookingCombo) {
        return bookingComboRepository.save(bookingCombo);
    }

    public BookingCombo getBookingComboById(Long id) {
        return bookingComboRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("BookingCombo not found"));
    }

    public BookingCombo updateBookingCombo(Long id, BookingCombo updatedBookingCombo) {
        BookingCombo existingBookingCombo = bookingComboRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("BookingCombo not found"));

        existingBookingCombo.setBooking(updatedBookingCombo.getBooking());
        existingBookingCombo.setCombo(updatedBookingCombo.getCombo());
        existingBookingCombo.setQuantity(updatedBookingCombo.getQuantity());
        existingBookingCombo.setPrice(updatedBookingCombo.getPrice());
        existingBookingCombo.setStatus(updatedBookingCombo.getStatus());

        return bookingComboRepository.save(existingBookingCombo);
    }

    public void deleteBookingCombo(Long id) {
        bookingComboRepository.deleteById(id);
    }
}