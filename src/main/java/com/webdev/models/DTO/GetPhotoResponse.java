package com.webdev.models.DTO;

public record GetPhotoResponse (
        Long id,
        String description,
        String category,
        String url
) {}
