package com.example.demo.service;

import com.example.demo.model.*;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class SchedulerService {

    private final RestTemplate restTemplate = new RestTemplate();

    private static final String TOKEN = "YOUR_TOKEN";

    public DepotResponse getDepots() {

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(TOKEN);

        HttpEntity<String> entity =
                new HttpEntity<>(headers);

        ResponseEntity<DepotResponse> response =
                restTemplate.exchange(
                        "http://4.224.186.213/evaluation-service/depots",
                        HttpMethod.GET,
                        entity,
                        DepotResponse.class
                );

        return response.getBody();
    }

    public VehicleResponse getVehicles() {

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(TOKEN);

        HttpEntity<String> entity =
                new HttpEntity<>(headers);

        ResponseEntity<VehicleResponse> response =
                restTemplate.exchange(
                        "http://4.224.186.213/evaluation-service/vehicles",
                        HttpMethod.GET,
                        entity,
                        VehicleResponse.class
                );

        return response.getBody();
    }
}