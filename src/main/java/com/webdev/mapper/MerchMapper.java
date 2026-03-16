package com.webdev.mapper;

import org.mapstruct.Mapper;
import com.webdev.models.DTO.GetMerchResponse;
import com.webdev.models.entity.Merch;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MerchMapper {
    List<GetMerchResponse> toGetMerchResponseList(List<Merch> merch);
}
