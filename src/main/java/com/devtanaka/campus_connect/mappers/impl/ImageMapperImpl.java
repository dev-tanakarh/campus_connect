package com.devtanaka.campus_connect.mappers.impl;

import org.springframework.stereotype.Component;

import com.devtanaka.campus_connect.mappers.ImageMapper;
import com.devtanaka.campus_connect.model.dto.ImageDto;
import com.devtanaka.campus_connect.model.entities.Image;

@Component
public class ImageMapperImpl implements ImageMapper {

    @Override
    public Image toImageEntity(ImageDto imageDto) {
        if (imageDto == null) return null;

        var image = new Image();
        image.setImageURL(imageDto.imageURL());
        image.setCoverImage(imageDto.isCoverImage());
        return image;
    }

    @Override
    public ImageDto toImageDto(Image image) {
        if (image == null) return null;

        return new ImageDto(
                image.getImageURL(),
                image.getRoom() != null ? image.getRoom().getId() : null,
                image.isCoverImage()
        );
    }

}