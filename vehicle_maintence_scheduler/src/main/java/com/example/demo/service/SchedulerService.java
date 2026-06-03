package com.example.demo.service;

import com.example.demo.model.*;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class SchedulerService {

    private final RestTemplate restTemplate = new RestTemplate();

    private static final String TOKEN = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJNYXBDbGFpbXMiOnsiYXVkIjoiaHR0cDovLzIwLjI0NC41Ni4xNDQvZXZhbHVhdGlvbi1zZXJ2aWNlIiwiZW1haWwiOiJndXB0YXByaXlhbnNodTI1NEBnbWFpbC5jb20iLCJleHAiOjE3ODA0NzA5OTYsImlhdCI6MTc4MDQ3MDA5NiwiaXNzIjoiQWZmb3JkIE1lZGljYWwgVGVjaG5vbG9naWVzIFByaXZhdGUgTGltaXRlZCIsImp0aSI6ImQ2YjE2N2I1LTljODMtNDAzYi04NjRlLTgwYTMwZDA3YjM5NCIsImxvY2FsZSI6ImVuLUlOIiwibmFtZSI6InByaXlhbnNodSBndXB0YSIsInN1YiI6ImIxNGFjOWE3LTYzZjItNDM2Zi04ZjU4LTYwYjg4NDJiMDg1NCJ9LCJlbWFpbCI6Imd1cHRhcHJpeWFuc2h1MjU0QGdtYWlsLmNvbSIsIm5hbWUiOiJwcml5YW5zaHUgZ3VwdGEiLCJyb2xsTm8iOiIyMzAyOTAwMTAwMTY5IiwiYWNjZXNzQ29kZSI6InNkV1dnYyIsImNsaWVudElEIjoiYjE0YWM5YTctNjNmMi00MzZmLThmNTgtNjBiODg0MmIwODU0IiwiY2xpZW50U2VjcmV0IjoiS1FYTXlyTUJ6S0ZkWld1cSJ9.1ym3szA_LEW6_IGvSwTvqZHke9jzLANbcbmZfu7ML6Q";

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