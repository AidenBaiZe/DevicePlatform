package org.example.model;

import java.time.LocalDateTime;

public class TemperatureRecord {
    private Long id;
    private String deviceID;
    private Double temperature ;
    private String timestamp;
    private LocalDateTime receivedAt;

    public TemperatureRecord() {}

    //create
    public TemperatureRecord(String deviceID, Double temperature, String timestamp) {
        this.deviceID = deviceID;
        this.temperature = temperature;
        this.timestamp = timestamp;
        this.receivedAt = LocalDateTime.now();
    }

    public TemperatureRecord(Long id, String deviceID, Double temperature, String timestamp, LocalDateTime receivedAt) {
        this.id = id;
        this.deviceID = deviceID;
        this.temperature = temperature;
        this.timestamp = timestamp;
        this.receivedAt = receivedAt;
    }

    public Long getId() {
        return id;
    }
    public String getDeviceID() {
        return deviceID;
    }
    public Double getTemperature() {
        return temperature;
    }
    public String getTimestamp() {
        return timestamp;
    }
    public LocalDateTime getReceivedAt() {
        return receivedAt;
    }

    public void setId(Long id) {
        this.id = id;
    }
    public void setDeviceID(String deviceID) {
        this.deviceID = deviceID;
    }
    public void setTemperature(Double temperature) {
        this.temperature = temperature;
    }
    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }
    public void setReceivedAt(LocalDateTime receivedAt) {
        this.receivedAt = receivedAt;
    }
    @Override
    public String toString() {
        return String.format(
                "TemperatureRecord{id=%d, deviceID='%s', temperature=%.2f, timestamp='%s', receivedAt=%s}",
                id, deviceID, temperature, timestamp, receivedAt
        );
    }
}
