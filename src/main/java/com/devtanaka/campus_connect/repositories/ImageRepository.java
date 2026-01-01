package com.devtanaka.campus_connect.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.devtanaka.campus_connect.model.entities.Image;

import java.util.List;

@Repository
public interface ImageRepository extends JpaRepository<Image, Long>{

    List<Image> findByRoomId(Long roomId);
}
