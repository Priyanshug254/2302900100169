package com.example.demo.service;

import com.example.demo.model.Notification;
import com.example.demo.model.NotificationResponse;
import com.example.demo.model.PriorityNotification;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class NotificationService {

    private final RestTemplate restTemplate = new RestTemplate();

    private static final String TOKEN = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJNYXBDbGFpbXMiOnsiYXVkIjoiaHR0cDovLzIwLjI0NC41Ni4xNDQvZXZhbHVhdGlvbi1zZXJ2aWNlIiwiZW1haWwiOiJndXB0YXByaXlhbnNodTI1NEBnbWFpbC5jb20iLCJleHAiOjE3ODA0NzA5OTYsImlhdCI6MTc4MDQ3MDA5NiwiaXNzIjoiQWZmb3JkIE1lZGljYWwgVGVjaG5vbG9naWVzIFByaXZhdGUgTGltaXRlZCIsImp0aSI6ImQ2YjE2N2I1LTljODMtNDAzYi04NjRlLTgwYTMwZDA3YjM5NCIsImxvY2FsZSI6ImVuLUlOIiwibmFtZSI6InByaXlhbnNodSBndXB0YSIsInN1YiI6ImIxNGFjOWE3LTYzZjItNDM2Zi04ZjU4LTYwYjg4NDJiMDg1NCJ9LCJlbWFpbCI6Imd1cHRhcHJpeWFuc2h1MjU0QGdtYWlsLmNvbSIsIm5hbWUiOiJwcml5YW5zaHUgZ3VwdGEiLCJyb2xsTm8iOiIyMzAyOTAwMTAwMTY5IiwiYWNjZXNzQ29kZSI6InNkV1dnYyIsImNsaWVudElEIjoiYjE0YWM5YTctNjNmMi00MzZmLThmNTgtNjBiODg0MmIwODU0IiwiY2xpZW50U2VjcmV0IjoiS1FYTXlyTUJ6S0ZkWld1cSJ9.1ym3szA_LEW6_IGvSwTvqZHke9jzLANbcbmZfu7ML6Q";

    public List<Notification> getNotifications() {

        String url =
                "http://4.224.186.213/evaluation-service/notifications";

        HttpHeaders headers = new HttpHeaders();

        headers.setBearerAuth(TOKEN);

        HttpEntity<String> entity =
                new HttpEntity<>(headers);

        ResponseEntity<NotificationResponse> response =
                restTemplate.exchange(
                        url,
                        HttpMethod.GET,
                        entity,
                        NotificationResponse.class
                );

        return response.getBody().getNotifications();
    }

    public List<PriorityNotification> getTopNotifications() {

        List<Notification> notifications = getNotifications();

        return notifications.stream()
                .map(n -> {

                    int score = switch (n.getType()) {
                        case "Placement" -> 3;
                        case "Result" -> 2;
                        case "Event" -> 1;
                        default -> 0;
                    };

                    return new PriorityNotification(
                            n.getID(),
                            n.getType(),
                            n.getMessage(),
                            n.getTimestamp(),
                            score
                    );
                })
                .sorted((a, b) ->
                        Integer.compare(
                                b.getPriorityScore(),
                                a.getPriorityScore()))
                .limit(10)
                .toList();
    }
}