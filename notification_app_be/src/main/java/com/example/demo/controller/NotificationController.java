package com.example.demo.controller;

import com.example.demo.model.Notification;
import com.example.demo.model.PriorityNotification;
import com.example.demo.service.NotificationService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(
            NotificationService notificationService) {

        this.notificationService = notificationService;
    }

    @GetMapping("/notifications")
    public List<Notification> getNotifications() {

        return notificationService.getNotifications();
    }

    @GetMapping("/top-notifications")
     public List<PriorityNotification> topNotifications() {

    return notificationService.getTopNotifications();
}
}