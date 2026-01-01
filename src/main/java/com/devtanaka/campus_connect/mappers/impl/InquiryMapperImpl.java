package com.devtanaka.campus_connect.mappers.impl;

import com.devtanaka.campus_connect.model.dto.InquiryDetailsDto;
import org.springframework.stereotype.Component;

import com.devtanaka.campus_connect.mappers.InquiryMapper;
import com.devtanaka.campus_connect.model.dto.InquiryDto;
import com.devtanaka.campus_connect.model.entities.Inquiry;

@Component
public class InquiryMapperImpl implements InquiryMapper{

    @Override
    public Inquiry toInquiryEntity(InquiryDto inquiryDto) {
        if (inquiryDto == null) return null;

        var inquiry = new Inquiry();
        inquiry.setMessage(inquiryDto.message());
        // guest and room should be set in service layer based on auth and roomId
        return inquiry;
    }

    @Override
    public InquiryDetailsDto toInquiryDto(Inquiry inquiry) {
        if (inquiry == null) return null;

        return new InquiryDetailsDto(
                inquiry.getId(),
                inquiry.getMessage(),
                inquiry.getStatus().name(),
                inquiry.getGuest() != null ? inquiry.getGuest().getId() : null,
                inquiry.getRoom() != null ? inquiry.getRoom().getId() : null,
                inquiry.getInquiryDate()
        );
    }

}
