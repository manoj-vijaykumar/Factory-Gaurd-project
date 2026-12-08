package com.example.fg_backend.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// import com.example.fg_backend.entity.MachineReading;
import com.example.fg_backend.entity.Readings;
// import com.example.fg_backend.repository.ReadingRepo;
import com.example.fg_backend.service.ReadingService;

import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;



@RestController 
@RequestMapping("/api/qa")
public class QAController {

    private final ReadingService readingService;
    // private final ReadingRepo readingRepo;

    
    
    
    // public QAController(ReadingService readingService, ReadingRepo readingRepo) {
    //     this.readingService = readingService;
    //     this.readingRepo = readingRepo;
    // }


    @GetMapping("/dashboard")
    public String getDashboard()
    {
        return "Welcome to QA Dashboard!";
    }

    public QAController(ReadingService readingService) {
        this.readingService = readingService;
    }

    @PostMapping("/readings")
    public Readings recordReading(@RequestBody Readings reading)
    {
        Readings new_readings=readingService.recordReading(reading);
        return new_readings;

    }

}
