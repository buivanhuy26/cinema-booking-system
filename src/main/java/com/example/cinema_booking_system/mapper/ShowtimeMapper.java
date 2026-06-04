package com.example.cinema_booking_system.mapper;

import com.example.cinema_booking_system.dto.ShowtimeDto;
import com.example.cinema_booking_system.entity.Showtime;

public class ShowtimeMapper {

    public static ShowtimeDto toDto(Showtime showtime) {

        return ShowtimeDto.builder()
                .id(showtime.getId())

                .movieId(
                        showtime.getMovie() != null
                                ? showtime.getMovie().getId()
                                : null
                )
                .movieTitle(
                        showtime.getMovie() != null
                                ? showtime.getMovie().getTitle()
                                : null
                )

                .roomId(
                        showtime.getRoom() != null
                                ? showtime.getRoom().getId()
                                : null
                )
                .roomName(
                        showtime.getRoom() != null
                                ? showtime.getRoom().getName()
                                : null
                )

                .cinemaId(
                        showtime.getRoom() != null
                                && showtime.getRoom().getCinema() != null
                                ? showtime.getRoom().getCinema().getId()
                                : null
                )
                .cinemaName(
                        showtime.getRoom() != null
                                && showtime.getRoom().getCinema() != null
                                ? showtime.getRoom().getCinema().getName()
                                : null
                )

                .startTime(
                        showtime.getStartTime() != null
                                ? showtime.getStartTime().toString()
                                : null
                )
                .endTime(
                        showtime.getEndTime() != null
                                ? showtime.getEndTime().toString()
                                : null
                )

                .basePrice(showtime.getBasePrice())
                .formatType(showtime.getFormatType())
                .status(showtime.getStatus())
                .build();
    }
}