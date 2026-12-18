package com.example.fg_backend.service;

import org.springframework.stereotype.Service;

import com.example.fg_backend.dto.EvaluationRequest;
import com.example.fg_backend.dto.EvaluationResponse;
import com.example.fg_backend.entity.Machine;
import com.example.fg_backend.entity.Readings;
import com.example.fg_backend.repository.MachineRepository;
import com.example.fg_backend.repository.ReadingsRepository;

@Service 
public class ReadingService {

    private final ReadingsRepository readingRepo;
    private final MachineRepository machineRepo;
    private final GoEvaluationService evalService;

    
    public ReadingService(ReadingsRepository readingRepo, MachineRepository machineRepo,
            GoEvaluationService evalService) {
        this.readingRepo = readingRepo;
        this.machineRepo = machineRepo;
        this.evalService = evalService;
        
    }


    public Readings recordReading(Readings reading)
    {
        Machine machine=machineRepo.findById(reading.getMachineNo()).orElseThrow(()->new RuntimeException("Machine number not found"));

        EvaluationRequest req=new EvaluationRequest(reading.getTemperature(), reading.getVibration(), machine.getTempLimit(),machine.getVibrationLimit());

        EvaluationResponse res=evalService.evaluate(req);

        reading.setStatus(res.getStatus());
        return readingRepo.save(reading);
    }
}
