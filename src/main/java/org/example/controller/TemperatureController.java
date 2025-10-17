package org.example.controller;

import org.example.model.TemperatureRecord;
import org.example.service.TemperatureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/temperature")
public class TemperatureController {
    
    @Autowired
    private TemperatureService temperatureService;

    @GetMapping("/all")
    public List<TemperatureRecord> getAllTemperatures() {
        return temperatureService.getAllTemperatures();
    }

    @GetMapping("/device/{deviceID}")
    public List<TemperatureRecord> getTemperaturesByDevice(@PathVariable String deviceID) {
        return temperatureService.getTemperaturesByDevice(deviceID);
    }

    @GetMapping("/recent/{limit}")
    public List<TemperatureRecord> getRecentTemperatures(@PathVariable int limit) {
        return temperatureService.getRecentTemperatures(limit);
    }

    @GetMapping("/stats")
    public String getStats() {
        int totalCount = temperatureService.getRecordCount();
        return "总记录数: " + totalCount;
    }
}
