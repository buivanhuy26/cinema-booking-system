package com.example.cinema_booking_system.service;

import com.example.cinema_booking_system.dto.CinemaDto;
import com.example.cinema_booking_system.entity.Cinema;
import com.example.cinema_booking_system.repository.CinemaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.cinema_booking_system.dto.CinemaDto;
import com.example.cinema_booking_system.mapper.CinemaMapper;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CinemaService {
    private final CinemaRepository cinemaRepository;
    public List<CinemaDto> getAllCinemas() {

        return cinemaRepository.findAll()
                .stream()
                .map(CinemaMapper::toDto)
                .toList();
    }
    public Cinema createCinema(Cinema cinema){
        return cinemaRepository.save(cinema);
    }

    public Cinema getCinemaByID(Long id) {
        return cinemaRepository.findById(id).orElse(null);
    }

    public Cinema updateCinema(Long id, Cinema cinema) {
        Cinema existingCinema = cinemaRepository.findById(id).orElse(null);

        if(existingCinema == null){
            return null;
        }
        existingCinema.setName(cinema.getName());
        existingCinema.setAddress(cinema.getAddress());
        existingCinema.setCity(cinema.getCity());
        existingCinema.setPhone(cinema.getPhone());
        existingCinema.setEmail(cinema.getEmail());
        existingCinema.setImageUrl(cinema.getImageUrl());
        existingCinema.setDescription(cinema.getDescription());
        existingCinema.setStatus(cinema.getStatus());
        return cinemaRepository.save(existingCinema);
    }

    public void deleteCinema(Long id) {
        cinemaRepository.deleteById(id);
    }

}
