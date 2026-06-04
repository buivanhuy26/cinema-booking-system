package com.example.cinema_booking_system.mapper;

import com.example.cinema_booking_system.dto.CinemaDto;
import com.example.cinema_booking_system.entity.Cinema;

public class CinemaMapper {

    public static CinemaDto toDto(Cinema cinema) {

        return CinemaDto.builder()
                .id(cinema.getId())
                .name(cinema.getName())
                .address(cinema.getAddress())
                .city(cinema.getCity())
                .phone(cinema.getPhone())
                .email(cinema.getEmail())
                .imageUrl(cinema.getImageUrl())
                .description(cinema.getDescription())
                .status(cinema.getStatus())
                .build();
    }
}