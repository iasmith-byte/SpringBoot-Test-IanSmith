package com.webdev.mapper;

import org.mapstruct.Mapper;
import com.webdev.models.DTO.GetPhotoResponse;
import com.webdev.models.entity.Photo;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PhotoMapper {

    List<GetPhotoResponse> toGetPhotoResponseList(List<Photo> photo);

}
