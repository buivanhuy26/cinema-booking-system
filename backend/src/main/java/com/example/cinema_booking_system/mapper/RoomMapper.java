package com.example.cinema_booking_system.mapper;

import com.example.cinema_booking_system.dto.RoomDto;
import com.example.cinema_booking_system.entity.Room;

public class RoomMapper {

    public static RoomDto toDto(Room room) {

        return RoomDto.builder()
                .id(room.getId())
                .name(room.getName())
                .status(room.getStatus())
                .cinemaId(
                        room.getCinema() != null
                                ? room.getCinema().getId()
                                : null
                )
                .cinemaName(
                        room.getCinema() != null
                                ? room.getCinema().getName()
                                : null
                )
                .build();
    }
}