package com.devtanaka.campus_connect.model.dto;

import java.time.LocalDate;

public record InquiryDetailsDto(
        Long id,
        String message,
        String status,
        Long guestId,
        Long roomId,
        LocalDate inquiryDate
) {
}
