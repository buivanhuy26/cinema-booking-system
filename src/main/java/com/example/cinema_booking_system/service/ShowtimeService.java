package com.example.cinema_booking_system.service;

import com.example.cinema_booking_system.entity.Showtime;
import com.example.cinema_booking_system.repository.ShowtimeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.cinema_booking_system.dto.ShowtimeDto;
import com.example.cinema_booking_system.mapper.ShowtimeMapper;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ShowtimeService {
    private final ShowtimeRepository showtimeRepository;

    public List<ShowtimeDto> getAllShowtimes() {
        return showtimeRepository.findAll()
                .stream()
                .map(ShowtimeMapper::toDto)
                .toList();
    }

    public Showtime createShowtime(Showtime showtime){
        return showtimeRepository.save(showtime);
    }

    public Showtime getShowtimeById(Long id) {
        return showtimeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Showtime not found"));
    }


    public Showtime updateShowtime(Long id, Showtime updatedShowtime) {

        Showtime existingShowtime = showtimeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Showtime not found"));

        existingShowtime.setStartTime(updatedShowtime.getStartTime());
        existingShowtime.setEndTime(updatedShowtime.getEndTime());
        existingShowtime.setBasePrice(updatedShowtime.getBasePrice());
        existingShowtime.setFormatType(updatedShowtime.getFormatType());
        existingShowtime.setStatus(updatedShowtime.getStatus());
        existingShowtime.setMovie(updatedShowtime.getMovie());
        existingShowtime.setRoom(updatedShowtime.getRoom());

        return showtimeRepository.save(existingShowtime);
    }


    public void deleteShowtime(Long id) {
        showtimeRepository.deleteById(id);
    }


}
