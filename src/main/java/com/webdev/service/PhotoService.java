package com.webdev.service;

import com.webdev.models.entity.File;
import com.webdev.repository.FileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import com.webdev.repository.PhotoRepository;
import com.webdev.models.DTO.GetPhotoResponse;
import com.webdev.models.entity.Photo;
import com.webdev.mapper.PhotoMapper;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PhotoService {

    @Autowired
     private FileRepository fileRepository;

    @Autowired
    PhotoMapper photoMapper;

    @Value("${photo.gallery.url}")
    private String galleryUrl;

    public List<GetPhotoResponse> getPhotos() {
        // 1. Fetch the list
        List<File> files = fileRepository.findByCategory("Live Photo");

        // 2. Use stream to map each 'file' into a 'GetPhotoResponse'
        return files.stream().map(file -> {
            GetPhotoResponse dto = new GetPhotoResponse();
            dto.setId(file.getId());
            dto.setDescription(file.getDescription());
            dto.setCategory(file.getCategory());

            // Build URLs using 'file' (the individual item in the loop)
            dto.setUrlSrc(galleryUrl + file.getName() + "." + file.getExtension());
            dto.setUrlThumb(galleryUrl + file.getName() + "s." + file.getExtension());

            return dto;
        }).collect(Collectors.toList());
    }
}

