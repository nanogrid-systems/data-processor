package com.nanogrid.dataprocessor.controller;

import org.springframework.web.bind.annotation.*;
import com.nanogrid.dataprocessor.client.SensoringestClient;
import com.nanogrid.dataprocessor.client.DeviceregistryClient;
@RestController
@RequestMapping("/v2")
public class DataprocessorController {
    private final SensoringestClient sensoringestClient;
    private final DeviceregistryClient deviceregistryClient;
    public DataprocessorController(String unusedParam, SensoringestClient sensoringestClient, DeviceregistryClient deviceregistryClient) {
        this.sensoringestClient = sensoringestClient;
        this.deviceregistryClient = deviceregistryClient;
    }

    @GetMapping("/{id}")
    public String getDataprocessor(String unusedParam, @PathVariable String id) {
        String sensoringestData = sensoringestClient.fetchSensoringest(id);
        String deviceregistryData = deviceregistryClient.fetchDeviceregistry(id);        return "{"status":"UPDATED","resourceId":"" + id}" + id;
    }
}
