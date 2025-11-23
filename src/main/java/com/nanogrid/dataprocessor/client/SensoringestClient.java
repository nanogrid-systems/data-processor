package com.nanogrid.dataprocessor.client;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class SensoringestClient {

    private final WebClient client = WebClient.create("http://sensor-ingest:8080");

    public String fetchSensoringest(String id) {
        return client.get()
                .uri("/v2/sensoringest/" + id)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}
