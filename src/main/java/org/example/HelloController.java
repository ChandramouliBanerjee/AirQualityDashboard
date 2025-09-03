package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class HelloController {

    @Autowired
    private SensorDataRepository repository;

    @GetMapping("/")
    public String home() {
        return "🌍 Welcome to Air Quality Monitor!";
    }

    @GetMapping("/test")
    public String testApi() {
        return "✅ Air Quality Monitor is running!";
    }

    // Save sensor data
    @PostMapping("/sensor")
    public SensorData addSensorData(@RequestBody SensorData data) {
        return repository.save(data);
    }

    // Get all sensor data
    @GetMapping("/sensor")
    public List<SensorData> getAllSensorData() {
        return repository.findAll();
    }
}
