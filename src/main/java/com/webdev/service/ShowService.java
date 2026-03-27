package com.webdev.service;
import com.webdev.mapper.ShowMapper;
import com.webdev.models.DTO.GetShowResponse;
import com.webdev.models.entity.Show;
import com.webdev.repository.ShowRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
@Service
public class ShowService {

    @Autowired
    private ShowRepository showRepository;

    @Autowired
    private ShowMapper showMapper;

    public List<GetShowResponse> getShowList() {
        List<Show> shows = showRepository.findAll();
        //create new arraylist to store each show
        List<GetShowResponse> dtos = new ArrayList<>();
        return showMapper.toGetShowResponseList(shows);
        //iterate through all shows
//        for(Show show : shows) {
//            //create new show object
//            GetShowResponse dto = new GetShowResponse();
//            dto.setId(show.getId());
//            dto.setName(show.getName());
//            dto.setVenue(show.getVenue());
//            dto.setDescription(show.getDescription());
//            dto.setShowTime(show.getShowTime());
//            dto.setShowDate(show.getShowDate());
//            dto.setTicketUrl(show.getTicketUrl());
//            dto.setTourImgUrl(show.getTourImgUrl());
//            dto.setIsSoldOut(show.isSoldOut());
//            dtos.add(dto);
//        }
//    return dtos;
    }

}