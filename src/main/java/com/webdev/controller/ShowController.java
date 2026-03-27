package com.webdev.controller;

import com.webdev.models.DTO.GetShowResponse;
import com.webdev.models.entity.Show;
import com.webdev.repository.ShowRepository;
import com.webdev.service.ShowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/shows")
@CrossOrigin("http://localhost:4200")

public class ShowController {

    @Autowired
    ShowService showService;

    @GetMapping
    public List<GetShowResponse> findAll() {
        return showService.getShowList();
    }
}
