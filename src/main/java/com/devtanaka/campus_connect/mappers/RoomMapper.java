package com.devtanaka.campus_connect.mappers;

import com.devtanaka.campus_connect.model.dto.RoomDetailsDto;
import com.devtanaka.campus_connect.model.dto.RoomDto;
import com.devtanaka.campus_connect.model.entities.Room;

public interface RoomMapper {
    Room toRoomEntity(RoomDto roomDto);
    RoomDetailsDto toRoomDetailsDto (Room room);
}
