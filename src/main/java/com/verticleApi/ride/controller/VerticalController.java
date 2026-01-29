package com.verticleApi.ride.controller;

import com.verticleApi.ride.entity.VerticalEntity;
import com.verticleApi.ride.service.VerticalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/verticle")
public class VerticalController {
    @Autowired
    private VerticalService service;

    @PostMapping("/save")
    public ResponseEntity<?> save(@RequestBody VerticalEntity entity) {
        try {
            VerticalEntity saved = service.save(entity);
            return ResponseEntity.ok(saved);
        }catch (RuntimeException e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/all")
    public ResponseEntity<List<VerticalEntity>> findAllData(){
        List<VerticalEntity> list= service.getAll();
        return ResponseEntity.ok(list);
    }

}
