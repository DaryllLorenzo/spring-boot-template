package com.example.connectionpostgres.Controllers;

import com.example.connectionpostgres.Entities.Dog;
import com.example.connectionpostgres.Services.DogService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class DogController {

    private final DogService dogService;

    public DogController(DogService dogService){
        this.dogService = dogService;
    }

    @GetMapping(path = "/get_dogs")
    public List<Dog> get_all_dogs(){
        return this.dogService.getAll();
    }
}
