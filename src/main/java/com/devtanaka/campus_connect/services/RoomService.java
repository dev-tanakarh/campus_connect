package com.devtanaka.campus_connect.services;

import com.devtanaka.campus_connect.model.dto.RoomDetailsDto;
import com.devtanaka.campus_connect.model.dto.RoomDto;

import java.util.List;

public interface RoomService {
    RoomDetailsDto postRoom(RoomDto roomDto, Long hostId);
    List<RoomDetailsDto> getAllRooms();
    RoomDetailsDto getRoomById(Long id);
    List<RoomDetailsDto> getAllRoomsPostedByUser(Long hostId);
    RoomDetailsDto updateRoomPosting(Long id, RoomDto roomDto);
    String deleteRoomPosting(Long id);

}
