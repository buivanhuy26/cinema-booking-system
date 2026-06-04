package com.example.cinema_booking_system.service;

import com.example.cinema_booking_system.entity.Booking;
import com.example.cinema_booking_system.repository.BookingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.cinema_booking_system.dto.BookingDto;
import com.example.cinema_booking_system.mapper.BookingMapper;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {
    private final BookingRepository bookingRepository;

    public List<BookingDto> getAllBookings(){

        return bookingRepository.findAll()
                .stream()
                .map(BookingMapper::toDto)
                .toList();
    }

    public Booking createBooking(Booking booking){
        return bookingRepository.save(booking);
    }

    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
    }

    public Booking updateBooking(Long id, Booking updatedBooking) {

        Booking existingBooking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        existingBooking.setCustomerName(updatedBooking.getCustomerName());
        existingBooking.setCustomerPhone(updatedBooking.getCustomerPhone());

        existingBooking.setBookingCode(updatedBooking.getBookingCode());

        existingBooking.setTotalPrice(updatedBooking.getTotalPrice());
        existingBooking.setDiscountAmount(updatedBooking.getDiscountAmount());
        existingBooking.setFinalPrice(updatedBooking.getFinalPrice());

        existingBooking.setBookingTime(updatedBooking.getBookingTime());
        existingBooking.setExpiredAt(updatedBooking.getExpiredAt());

        existingBooking.setStatus(updatedBooking.getStatus());

        existingBooking.setShowtime(updatedBooking.getShowtime());
        existingBooking.setUser(updatedBooking.getUser());

        return bookingRepository.save(existingBooking);
    }

    public void deleteBooking(Long id) {
        bookingRepository.deleteById(id);
    }
}
