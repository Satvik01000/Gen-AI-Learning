package com.personalprojects.genailearning.Service;

import com.personalprojects.genailearning.Entity.HealthModel;
import org.springframework.stereotype.Service;

@Service
public class HealthCheckService {

    private final HealthModel healthModel;

    public HealthCheckService(HealthModel healthModel) {
        this.healthModel = healthModel;
    }

    public HealthModel checkHealth() {
        return new HealthModel("Server is up and running");
    }
}
