package com.devtanaka.campus_connect.model.dto;

public record InquiryDto(
    String message,
    Long roomId,
    Long guestId
) {

}
