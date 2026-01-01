package com.devtanaka.campus_connect.model.dto;

public record ImageDto(
    String imageURL,
    Long roomID,
    boolean isCoverImage
) {

}
