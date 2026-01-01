package com.devtanaka.campus_connect.mappers;

import com.devtanaka.campus_connect.model.dto.ImageDto;
import com.devtanaka.campus_connect.model.entities.Image;

public interface ImageMapper {
    Image toImageEntity(ImageDto imageDto);
    ImageDto toImageDto(Image image);
}
