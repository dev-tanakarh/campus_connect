package com.devtanaka.campus_connect.services;

import com.devtanaka.campus_connect.model.dto.InquiryDetailsDto;
import com.devtanaka.campus_connect.model.dto.InquiryDto;

import java.util.List;

public interface InquiryService {
    InquiryDetailsDto makeInquiry(InquiryDto inquiryDto);

    InquiryDetailsDto updateInquiry(Long inquiryId, InquiryDto inquiryDto);

    void deleteInquiry(Long inquiryId);

    List<InquiryDetailsDto> getInquiriesForRoom(Long roomId);
}
