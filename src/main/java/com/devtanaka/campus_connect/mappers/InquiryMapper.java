package com.devtanaka.campus_connect.mappers;

import com.devtanaka.campus_connect.model.dto.InquiryDetailsDto;
import com.devtanaka.campus_connect.model.dto.InquiryDto;
import com.devtanaka.campus_connect.model.entities.Inquiry;

public interface InquiryMapper {
    Inquiry toInquiryEntity(InquiryDto inquiryDto);
    InquiryDetailsDto toInquiryDto(Inquiry inquiry);
}
