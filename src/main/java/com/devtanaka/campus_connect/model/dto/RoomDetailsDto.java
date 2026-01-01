package com.devtanaka.campus_connect.model.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record RoomDetailsDto(
    Long id,
    UserDto host,
    List<String> amenities,
    BigDecimal price,
    Integer roomCapacity,
    List<ImageDto> images,
    LocalDate datePosted
) {

}
