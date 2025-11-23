package com.nanogrid.dataprocessor.client;

import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class DeviceregistryClient {

    private final WebClient client = WebClient.create("http://device-registry:8080");

    public String fetchDeviceregistry(String id) {
        return client.get()
                .uri("/v2/deviceregistry/" + id)
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}
