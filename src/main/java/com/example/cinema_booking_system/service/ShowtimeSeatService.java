package com.example.cinema_booking_system.service;

import com.example.cinema_booking_system.entity.ShowtimeSeat;
import com.example.cinema_booking_system.repository.ShowtimeSeatRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ShowtimeSeatService {
    private final ShowtimeSeatRepository showtimeSeatRepository;

    public List<ShowtimeSeat> getAllShowtimeSeats(){
        return showtimeSeatRepository.findAll();
    }

    public ShowtimeSeat createShowtimeSeat(ShowtimeSeat showtimeSeat){
        return showtimeSeatRepository.save(showtimeSeat);
    }

    public ShowtimeSeat getShowtimeSeatById(Long id) {
        return showtimeSeatRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("ShowtimeSeat not found"));
    }

    public ShowtimeSeat updateShowtimeSeat(
            Long id,
            ShowtimeSeat updatedShowtimeSeat
    ) {

        ShowtimeSeat existingShowtimeSeat =
                showtimeSeatRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("ShowtimeSeat not found"));

        existingShowtimeSeat.setStatus(updatedShowtimeSeat.getStatus());

        existingShowtimeSeat.setLockedUntil(
                updatedShowtimeSeat.getLockedUntil()
        );

        existingShowtimeSeat.setLockedByUser(
                updatedShowtimeSeat.getLockedByUser()
        );

        return showtimeSeatRepository.save(existingShowtimeSeat);
    }

    public void deleteShowtimeSeat(Long id) {
        showtimeSeatRepository.deleteById(id);
    }
}
