package com.example.springkafka.controller;

import com.example.springkafka.model.ApiResponse;
import com.example.springkafka.service.LivePricingFeedSimulatorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/live-simulator")
public class LiveSimulatorController {

    private final LivePricingFeedSimulatorService simulatorService;

    public LiveSimulatorController(LivePricingFeedSimulatorService simulatorService) {
        this.simulatorService = simulatorService;
    }

    @PostMapping("/start")
    public ResponseEntity<ApiResponse> startSimulator() {
        return ResponseEntity.ok(simulatorService.startSimulator());
    }

    @PostMapping("/stop")
    public ResponseEntity<ApiResponse> stopSimulator() {
        return ResponseEntity.ok(simulatorService.stopSimulator());
    }

    @GetMapping("/status")
    public ResponseEntity<ApiResponse> status() {
        String message = simulatorService.isRunning() ? "Live feed simulator is running." : "Live feed simulator is stopped.";
        return ResponseEntity.ok(new ApiResponse("SUCCESS", message));
    }

    @PostMapping("/publish-once")
    public ResponseEntity<ApiResponse> publishOnce() {
        return ResponseEntity.ok(simulatorService.publishOneEvent());
    }
}
