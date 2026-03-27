package com.webdev.mapper;

import com.webdev.models.DTO.GetShowResponse;
import com.webdev.models.entity.Merch;
import com.webdev.models.entity.Show;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ShowMapper {
    List<GetShowResponse> toGetShowResponseList(List<Show> showList);
}
