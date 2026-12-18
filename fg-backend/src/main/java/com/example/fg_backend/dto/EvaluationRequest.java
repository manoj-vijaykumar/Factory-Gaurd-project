package com.example.fg_backend.dto;

public class EvaluationRequest {
    private Double temperature;
    private Double vibration;
    private Double temperatureLimit;
    private Double vibrationLimit;
    public EvaluationRequest(Double temperature, Double vibration, Double temperatureLimit, Double vibrationLimit) {
        this.temperature = temperature;
        this.vibration = vibration;
        this.temperatureLimit = temperatureLimit;
        this.vibrationLimit = vibrationLimit;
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
    public Double getTemperatureLimit() {
        return temperatureLimit;
    }
    public void setTemperatureLimit(Double temperatureLimit) {
        this.temperatureLimit = temperatureLimit;
    }
    public Double getVibrationLimit() {
        return vibrationLimit;
    }
    public void setVibrationLimit(Double vibrationLimit) {
        this.vibrationLimit = vibrationLimit;
    }

    
}
