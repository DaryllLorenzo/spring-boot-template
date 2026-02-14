package com.example.connectionpostgres.Services;

import com.example.connectionpostgres.Entities.Dog;
import com.example.connectionpostgres.Repositories.DogRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DogService {

    private final DogRepository dogRepository;

    public DogService(DogRepository dogRepository) {
        this.dogRepository = dogRepository;
    }

    public List<Dog> getAll(){
        return this.dogRepository.findAll();
    }
}
