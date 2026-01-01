package com.devtanaka.campus_connect.repositories;

import com.devtanaka.campus_connect.model.dto.RoomDetailsDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.devtanaka.campus_connect.model.entities.Room;

import java.util.List;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long>{

    List<Room> findByHostId(Long hostId);
}
