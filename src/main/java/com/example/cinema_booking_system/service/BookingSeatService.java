package com.example.cinema_booking_system.service;

import com.example.cinema_booking_system.entity.BookingSeat;
import com.example.cinema_booking_system.repository.BookingSeatRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingSeatService {

    private final BookingSeatRepository bookingSeatRepository;

    public List<BookingSeat> getAllBookingSeats() {
        return bookingSeatRepository.findAll();
    }

    public BookingSeat createBookingSeat(BookingSeat bookingSeat) {
        return bookingSeatRepository.save(bookingSeat);
    }

    public BookingSeat getBookingSeatById(Long id) {
        return bookingSeatRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("BookingSeat not found"));
    }

    public BookingSeat updateBookingSeat(Long id, BookingSeat updatedBookingSeat) {

        BookingSeat existingBookingSeat = bookingSeatRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("BookingSeat not found"));

        existingBookingSeat.setBooking(updatedBookingSeat.getBooking());
        existingBookingSeat.setSeat(updatedBookingSeat.getSeat());

        return bookingSeatRepository.save(existingBookingSeat);
    }

    public void deleteBookingSeat(Long id) {
        bookingSeatRepository.deleteById(id);
    }
}