package com.devtanaka.campus_connect.controllers;

import com.devtanaka.campus_connect.model.dto.ImageDto;
import com.devtanaka.campus_connect.services.ImageService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/images")
@RequiredArgsConstructor
public class ImageController {
    private final ImageService imageService;


    @PostMapping("/post_image")
    public ImageDto postImage(@RequestBody ImageDto imageDto) {
        return imageService.uploadImage(imageDto);
    }

    @GetMapping("/room/{room_id}")
    public List<ImageDto> getAllImagesForRoom(@PathVariable long room_id) {
        return imageService.getAllImagesForRoom(room_id);
    }

    @GetMapping("{id}")
    public ImageDto getImageById(@PathVariable long id) {
        return imageService.getImageById(id);
    }

    @DeleteMapping("{id}")
    public void deleteImageById(@PathVariable long id) {
        imageService.deleteImageById(id);
    }

}
