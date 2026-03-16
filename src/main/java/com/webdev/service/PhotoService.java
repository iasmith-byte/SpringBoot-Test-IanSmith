package com.webdev.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import com.webdev.repository.PhotoRepository;
import com.webdev.models.DTO.GetPhotoResponse;
import com.webdev.models.entity.Photo;
import com.webdev.mapper.PhotoMapper;

import java.util.List;

@Service
public class PhotoService {

    @Autowired
    PhotoRepository photoRepository;

    @Autowired
    PhotoMapper photoMapper;

    @Value("${photo.gallery.url}")
    private String galleryUrl;

    public List<GetPhotoResponse> getPhotos() {
        List<Photo> photos = photoRepository.findAll();
        return photoMapper.toGetPhotoResponseList(photos);
    }
}
