package com.example.cinema_booking_system.service;

import com.example.cinema_booking_system.entity.Seat;
import com.example.cinema_booking_system.repository.SeatRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SeatService {

    private final SeatRepository seatRepository;

    public List<Seat> getAllSeats() {
        return seatRepository.findAll();
    }

    public Seat createSeat(Seat seat) {
        return seatRepository.save(seat);
    }

    public Seat getSeatById(Long id) {
        return seatRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Seat not found"));
    }

    public Seat updateSeat(Long id, Seat updatedSeat) {

        Seat existingSeat = seatRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Seat not found"));

        existingSeat.setSeatNumber(updatedSeat.getSeatNumber());
        existingSeat.setSeatType(updatedSeat.getSeatType());
        existingSeat.setRoom(updatedSeat.getRoom());
        existingSeat.setSeatRow(updatedSeat.getSeatRow());
        existingSeat.setSeatColumn(updatedSeat.getSeatColumn());
        existingSeat.setStatus(updatedSeat.getStatus());
        return seatRepository.save(existingSeat);
    }

    public void deleteSeat(Long id) {
        seatRepository.deleteById(id);
    }
}