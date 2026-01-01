package com.devtanaka.campus_connect.mappers.impl;

import com.devtanaka.campus_connect.mappers.ImageMapper;
import com.devtanaka.campus_connect.model.dto.UserDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import com.devtanaka.campus_connect.mappers.RoomMapper;
import com.devtanaka.campus_connect.model.dto.RoomDetailsDto;
import com.devtanaka.campus_connect.model.dto.RoomDto;
import com.devtanaka.campus_connect.model.entities.Room;

import java.util.ArrayList;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class RoomMapperImpl implements RoomMapper{

    private final ImageMapper imageMapper;

    @Override
    public Room toRoomEntity(RoomDto roomDto) {
        if (roomDto == null) return null;

        var room = new Room();
        room.setRoomCapacity(roomDto.roomCapacity());
        room.setPrice(roomDto.price());
        room.setAmenities(roomDto.amenities() != null ? new ArrayList<>(roomDto.amenities()): new ArrayList<>());
        return room;
    }

    @Override
    public RoomDetailsDto toRoomDetailsDto(Room room) {
        if (room == null) return null;

        return new RoomDetailsDto(
                room.getId(),
                new UserDto(
                        room.getHost().getName(),
                        room.getHost().getEmail(),
                        room.getHost().getPasswordHash(),
                        room.getHost().getPhone(),
                        room.getHost().getRole()
                ),
                room.getAmenities() != null ? room.getAmenities() :
                        java.util.List.of(),
                room.getPrice(),
                room.getRoomCapacity(),
                room.getImages() != null ?
                        room.getImages().stream().map(imageMapper::toImageDto).collect(Collectors.toList()) :
                        java.util.List.of(),
                room.getDatePosted()
        );
    }

}
