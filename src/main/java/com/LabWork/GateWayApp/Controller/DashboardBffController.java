package com.LabWork.GateWayApp.Controller;

import com.LabWork.GateWayApp.Service.DashboardBffService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/bff/dashboard")
public class DashboardBffController {

    private final DashboardBffService dashboardBffService;

    public DashboardBffController(DashboardBffService dashboardBffService) {
        this.dashboardBffService = dashboardBffService;
    }

    @GetMapping
    public ResponseEntity<?> dashboard(
            @RequestHeader("Authorization") String token) {

        return ResponseEntity.ok(
                dashboardBffService.getDashboardData(token)
        );
    }
}

