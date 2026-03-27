package com.webdev.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.webdev.models.DTO.GetPhotoResponse;
import com.webdev.service.PhotoService;

import java.util.List;

@RestController
@RequestMapping("/api/category")
@CrossOrigin("http://localhost:4200")

public class PhotoController {
    @Autowired
    private PhotoService photoService;

    @GetMapping
    public List<GetPhotoResponse> getAll() {
        return photoService.getPhotos();
    }
}
