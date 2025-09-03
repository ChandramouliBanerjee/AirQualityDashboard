package org.example;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class SensorData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private float pm25;
    private float pm10;
    private float co2;
    private String location;
    private String timestamp;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public float getPm25() { return pm25; }
    public void setPm25(float pm25) { this.pm25 = pm25; }

    public float getPm10() { return pm10; }
    public void setPm10(float pm10) { this.pm10 = pm10; }

    public float getCo2() { return co2; }
    public void setCo2(float co2) { this.co2 = co2; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
}
