package com.personalprojects.genailearning.Controller;

import com.personalprojects.genailearning.Entity.HealthModel;
import com.personalprojects.genailearning.Service.HealthCheckService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/health")
public class HealthController {
    private final HealthCheckService healthCheckService;

    public HealthController(HealthCheckService healthCheckService){
        this.healthCheckService = healthCheckService;
    }

    @GetMapping
    public String checkHealth() {
        HealthModel output = healthCheckService.checkHealth();

        return output.getStaus();
    }
}