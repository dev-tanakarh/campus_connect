package com.devtanaka.campus_connect.services.impl;

import com.devtanaka.campus_connect.mappers.ImageMapper;
import com.devtanaka.campus_connect.model.dto.ImageDto;
import com.devtanaka.campus_connect.model.entities.Image;
import com.devtanaka.campus_connect.model.entities.Room;
import com.devtanaka.campus_connect.repositories.ImageRepository;
import com.devtanaka.campus_connect.repositories.RoomRepository;
import com.devtanaka.campus_connect.services.ImageService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class ImageServiceImpl implements ImageService {
    private final ImageRepository imageRepository;
    private final RoomRepository roomRepository;
    private final ImageMapper imageMapper;


    @Override
    public ImageDto uploadImage(ImageDto imageDto) {
        Image image = imageMapper.toImageEntity(imageDto);

        Room room = roomRepository.findById(imageDto.roomID())
                .orElseThrow(() -> new RuntimeException("Room not found"));

        image.setRoom(room);
        image = imageRepository.save(image);

        return imageMapper.toImageDto(image);
    }

    @Override
    public List<ImageDto> getAllImagesForRoom(Long roomId) {
        return imageRepository.findByRoomId(roomId)
                .stream()
                .map(imageMapper::toImageDto)
                .collect(Collectors.toList());
    }

    @Override
    public ImageDto getImageById(Long imageId) {
        Image image = imageRepository.findById(imageId)
                .orElseThrow(() -> new RuntimeException("Image not found"));
        return imageMapper.toImageDto(image);
    }

    @Override
    public void deleteImageById(Long imageId) {
        imageRepository.deleteById(imageId);
    }
}
