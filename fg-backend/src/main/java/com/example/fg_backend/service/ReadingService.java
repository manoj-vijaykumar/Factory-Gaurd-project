package com.example.fg_backend.service;

import org.springframework.stereotype.Service;

import com.example.fg_backend.entity.Readings;
import com.example.fg_backend.repository.ReadingsRepository;

@Service 
public class ReadingService {

    private final ReadingsRepository readingRepo;

    public ReadingService(ReadingsRepository readingRepo) {
        this.readingRepo = readingRepo;
    }

    public Readings recordReading(Readings reading)
    {
        return readingRepo.save(reading);
    }
}
