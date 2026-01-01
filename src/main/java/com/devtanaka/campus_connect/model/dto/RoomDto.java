package com.devtanaka.campus_connect.model.dto;



import java.math.BigDecimal;
import java.util.List;

public record RoomDto(
    List <String> amenities,
    BigDecimal price,
    Integer roomCapacity,
    List<String> imageUrls
) {

}
