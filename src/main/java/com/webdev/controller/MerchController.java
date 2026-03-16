package com.webdev.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.webdev.models.DTO.GetMerchResponse;
import com.webdev.models.entity.Merch;
import com.webdev.service.MerchService;

import java.util.List;

@RestController
@RequestMapping("/api/merch")
@CrossOrigin("http://localhost:4200")
public class MerchController {

    @Autowired
    MerchService merchService;

    @GetMapping
    public List<GetMerchResponse> getAll() {
        return merchService.getMerchList();
    }

    @DeleteMapping("/{id}")
    public void deleteMerchById(@PathVariable Long id) {
       this.merchService.deleteMerchbyId(id);
    }

    @PostMapping
    public void addMerch(@RequestBody Merch merch) {
         merchService.addMerch(merch);
    }

}
