package com.example.cinema_booking_system.service;

import com.example.cinema_booking_system.entity.Room;
import com.example.cinema_booking_system.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.Optional;
import java.util.List;
import com.example.cinema_booking_system.dto.RoomDto;
import com.example.cinema_booking_system.mapper.RoomMapper;
@Service
@RequiredArgsConstructor
public class RoomService {
    private final RoomRepository roomRepository;

    public List<RoomDto> getAllRooms() {
        return roomRepository.findAll()
                .stream()
                .map(RoomMapper::toDto)
                .toList();
    }

    public Room createRoom(Room room){
        return roomRepository.save(room);
    }

    public Room getRoomById(Long id) {
        return roomRepository.findById(id).orElse(null);
    }

    public Room updateRoom(Long id, Room room) {

        Room existingRoom = roomRepository.findById(id).orElse(null);

        if (existingRoom == null) {
            return null;
        }

        existingRoom.setName(room.getName());
        existingRoom.setStatus(room.getStatus());
        existingRoom.setCinema(room.getCinema());

        return roomRepository.save(existingRoom);
    }


    public void deleteRoom(Long id) {
        roomRepository.deleteById(id);
    }
}
