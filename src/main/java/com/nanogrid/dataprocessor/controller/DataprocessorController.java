package com.nanogrid.dataprocessor.controller;

import org.springframework.web.bind.annotation.*;
import com.nanogrid.dataprocessor.client.SensoringestClient;
import com.nanogrid.dataprocessor.client.DeviceregistryClient;
@RestController
@RequestMapping("/dataprocessor")
public class DataprocessorController {
    private final SensoringestClient sensoringestClient;
    private final DeviceregistryClient deviceregistryClient;
    public DataprocessorController(SensoringestClient sensoringestClient, DeviceregistryClient deviceregistryClient) {
        this.sensoringestClient = sensoringestClient;
        this.deviceregistryClient = deviceregistryClient;
    }

    @GetMapping("/{id}")
    public String getDataprocessor(@PathVariable String id) {
        String sensoringestData = sensoringestClient.fetchSensoringest(id);
        String deviceregistryData = deviceregistryClient.fetchDeviceregistry(id);        return "data-processor data for ID: " + id;
    }
}
