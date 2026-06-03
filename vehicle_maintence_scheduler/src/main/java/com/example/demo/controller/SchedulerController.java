package com.example.demo.controller;

import com.example.demo.model.DepotResponse;
import com.example.demo.model.VehicleResponse;
import com.example.demo.service.SchedulerService;
import org.springframework.web.bind.annotation.*;

@RestController
public class SchedulerController {

    private final SchedulerService schedulerService;

    public SchedulerController(
            SchedulerService schedulerService) {
        this.schedulerService = schedulerService;
    }

    @GetMapping("/depots")
    public DepotResponse depots() {
        return schedulerService.getDepots();
    }

    @GetMapping("/vehicles")
    public VehicleResponse vehicles() {
        return schedulerService.getVehicles();
    }
}