package com.example.fg_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.fg_backend.entity.Readings;

@Repository 
public interface ReadingsRepository extends JpaRepository<Readings,Long> {

}
