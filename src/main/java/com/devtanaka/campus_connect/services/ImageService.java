package com.devtanaka.campus_connect.services;

import com.devtanaka.campus_connect.model.dto.ImageDto;

import java.util.List;

public interface ImageService {
    ImageDto uploadImage(ImageDto imageDto);

    List<ImageDto> getAllImagesForRoom(Long roomId);

    ImageDto getImageById(Long imageId);

    void deleteImageById(Long imageId);
}
