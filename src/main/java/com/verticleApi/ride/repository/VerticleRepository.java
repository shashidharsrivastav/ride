package com.verticleApi.ride.repository;

import com.verticleApi.ride.entity.VerticalEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface VerticleRepository extends JpaRepository<VerticalEntity,Integer> {

    Optional<VerticalEntity> findByEmail(String email);
}
