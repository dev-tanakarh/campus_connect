package com.devtanaka.campus_connect.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.devtanaka.campus_connect.model.entities.Inquiry;

import java.util.List;

@Repository
public interface InquiryRepository extends JpaRepository<Inquiry, Long>{
    List<Inquiry> findByRoomId(Long roomId);
}
