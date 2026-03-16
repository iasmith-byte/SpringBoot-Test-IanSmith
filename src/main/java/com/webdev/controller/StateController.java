package com.webdev.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import com.webdev.repository.StatesRepository;
import com.webdev.models.entity.States;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
public class StateController {

    @Autowired
    StatesRepository statesRepository;

    @GetMapping("/states")
    public List<States> getStates(){
        return statesRepository.findAll();
    }

    @GetMapping("/states/{code}")
    public States getStates(@PathVariable String code){
        return statesRepository.findByCode(code);
    }
    @PostMapping("/states")
    public States createStates(@RequestBody States states){

        return statesRepository.save(states);
    }

    @PutMapping("/states/{id}")
    public States updateStates(@PathVariable Long id, @RequestBody States states){
        states.setId(id);
        //TODO: Fuck this one
        return statesRepository.saveAndFlush(states);
    }

    @DeleteMapping("/states/code/{code}")
    @Transactional
    public void deleteStatesByCode(@PathVariable String code){
        statesRepository.deleteByCode(code);
    }

    @DeleteMapping("/states/id/{id}")
    @Transactional
    public void deleteStatesById(@PathVariable Long id){
        statesRepository.deleteById(id);
    }

}
