package com.example.fg_backend.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="readings")
public class Readings {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private Long machineNo;
    @Column(nullable=false)
    private Double temperature;
    @Column(nullable=false)
    private Double vibration;
    @Column
    private String status = "PENDING";

    private LocalDateTime recordedAt= LocalDateTime.now();

    public Readings() {
    }

    

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getMachineNo() {
        return machineNo;
    }

    public void setMachineNo(Long machineNo) {
        this.machineNo = machineNo;
    }

    public Double getTemperature() {
        return temperature;
    }

    public void setTemperature(Double temperature) {
        this.temperature = temperature;
    }

    public Double getVibration() {
        return vibration;
    }

    public void setVibration(Double vibration) {
        this.vibration = vibration;
    }

    public LocalDateTime getRecordedAt() {
        return recordedAt;
    }

    public void setRecordedAt(LocalDateTime recordedAt) {
        this.recordedAt = recordedAt;
    }

    


    public String getStatus() {
        return status;
    }



    public void setStatus(String status) {
        this.status = status;
    }

    
    
}
