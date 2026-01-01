package com.devtanaka.campus_connect.services.impl;

import com.devtanaka.campus_connect.mappers.InquiryMapper;
import com.devtanaka.campus_connect.model.dto.InquiryDetailsDto;
import com.devtanaka.campus_connect.model.dto.InquiryDto;
import com.devtanaka.campus_connect.model.entities.Inquiry;
import com.devtanaka.campus_connect.model.entities.Room;
import com.devtanaka.campus_connect.model.entities.User;
import com.devtanaka.campus_connect.repositories.InquiryRepository;
import com.devtanaka.campus_connect.repositories.RoomRepository;
import com.devtanaka.campus_connect.repositories.UserRepository;
import com.devtanaka.campus_connect.services.InquiryService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class InquiryServiceImpl implements InquiryService {

    private final InquiryRepository inquiryRepository;
    private final UserRepository userRepository;
    private final RoomRepository roomRepository;
    private final InquiryMapper inquiryMapper;

    @Override
    public InquiryDetailsDto makeInquiry(InquiryDto inquiryDto) {
        Inquiry inquiry = inquiryMapper.toInquiryEntity(inquiryDto);

        User guest = userRepository.findById(inquiryDto.guestId())
                .orElseThrow(() -> new RuntimeException("Guest not found"));

        Room room = roomRepository.findById(inquiryDto.roomId())
                .orElseThrow(() -> new RuntimeException("Room not found"));

        inquiry.setGuest(guest);
        inquiry.setRoom(room);

        inquiry = inquiryRepository.save(inquiry);

        return inquiryMapper.toInquiryDto(inquiry);
    }

    @Override
    public InquiryDetailsDto updateInquiry(Long inquiryId, InquiryDto inquiryDto) {
        Inquiry inquiry = inquiryRepository.findById(inquiryId)
                .orElseThrow(() -> new RuntimeException("Inquiry not found"));

        inquiry.setMessage(inquiryDto.message());
        inquiry = inquiryRepository.save(inquiry);

        return inquiryMapper.toInquiryDto(inquiry);
    }

    @Override
    public void deleteInquiry(Long inquiryId) {
        inquiryRepository.deleteById(inquiryId);
    }

    @Override
    public List<InquiryDetailsDto> getInquiriesForRoom(Long roomId) {
        return inquiryRepository.findByRoomId(roomId)
                .stream()
                .map(inquiryMapper::toInquiryDto)
                .collect(Collectors.toList());
    }
}
