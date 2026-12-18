package com.example.fg_backend.dto;

import java.util.List;

public class EvaluationResponse {
    private String status;
    private String message;
    private List<String> reasons;
    public EvaluationResponse(String status, String message, List<String> reasons) {
        this.status = status;
        this.message = message;
        this.reasons = reasons;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        this.message = message;
    }
    public List<String> getReasons() {
        return reasons;
    }
    public void setReasons(List<String> reasons) {
        this.reasons = reasons;
    }
    
    
}
