package com.devtanaka.campus_connect.services.impl;

import com.devtanaka.campus_connect.mappers.RoomMapper;
import com.devtanaka.campus_connect.model.dto.RoomDetailsDto;
import com.devtanaka.campus_connect.model.dto.RoomDto;
import com.devtanaka.campus_connect.model.entities.Room;
import com.devtanaka.campus_connect.model.entities.User;
import com.devtanaka.campus_connect.repositories.RoomRepository;
import com.devtanaka.campus_connect.repositories.UserRepository;
import com.devtanaka.campus_connect.services.RoomService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class RoomServiceImpl implements RoomService {

    private final RoomRepository roomRepository;
    private final UserRepository userRepository;
    private final RoomMapper roomMapper;

    @Override
    public RoomDetailsDto postRoom(RoomDto roomDto, Long hostId) {
        Room room = roomMapper.toRoomEntity(roomDto);
        User host = userRepository.findById(hostId)
                .orElseThrow(() -> new RuntimeException("Host not found"));
        room.setHost(host);
        room = roomRepository.save(room);
        return roomMapper.toRoomDetailsDto(room);
    }

    @Override
    public List<RoomDetailsDto> getAllRooms() {
        return roomRepository.findAll()
                .stream()
                .map(roomMapper::toRoomDetailsDto)
                .collect(Collectors.toList());
    }

    @Override
    public RoomDetailsDto getRoomById(Long id) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Room not found"));
        return roomMapper.toRoomDetailsDto(room);
    }

    @Override
    public List<RoomDetailsDto> getAllRoomsPostedByUser(Long hostId) {
        return roomRepository.findByHostId(hostId)
                .stream()
                .map(roomMapper::toRoomDetailsDto)
                .collect(Collectors.toList());
    }

    @Override
    public RoomDetailsDto updateRoomPosting(Long id, RoomDto roomDto) {
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Room not found"));
        room.setPrice(roomDto.price());
        room.setRoomCapacity(roomDto.roomCapacity());
        room.setAmenities(roomDto.amenities());
        room = roomRepository.save(room);
        return roomMapper.toRoomDetailsDto(room);
    }

    @Override
    public String deleteRoomPosting(Long id) {
        roomRepository.deleteById(id);
        return "Post deleted";
    }
}
