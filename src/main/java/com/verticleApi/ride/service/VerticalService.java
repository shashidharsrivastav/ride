package com.verticleApi.ride.service;

import com.verticleApi.ride.entity.VerticalEntity;
import com.verticleApi.ride.repository.VerticleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VerticalService {
    @Autowired
    private VerticleRepository repository;

    public VerticalEntity save( VerticalEntity entity) {
        Optional<VerticalEntity> existing= repository.findByEmail(entity.getEmail());
        if(existing.isPresent()){
            throw new RuntimeException("This email is already exists.");
        }
        return repository.save(entity);
    }

    public List<VerticalEntity> getAll() {
        return repository.findAll();
    }
}
