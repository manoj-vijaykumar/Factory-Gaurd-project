package com.example.fg_backend.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.example.fg_backend.dto.EvaluationRequest;
import com.example.fg_backend.dto.EvaluationResponse;

@Service
public class GoEvaluationService {

    private final RestClient rc;

    public GoEvaluationService() {
        this.rc = RestClient.builder().baseUrl("http://localhost:8081").build();
    }

    public EvaluationResponse evaluate(EvaluationRequest req)
    {
        return rc.post().uri("/evaluate").body(req).retrieve().body(EvaluationResponse.class);
    }

    
    
}
