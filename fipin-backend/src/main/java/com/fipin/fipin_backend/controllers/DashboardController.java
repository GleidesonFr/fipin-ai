package com.fipin.fipin_backend.controllers;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fipin.fipin_backend.services.DashboardService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Object>> getDashboardInfo(@PathVariable UUID userId) {
        List<Object> dashboard = dashboardService.getDashboardInfo(userId);
        return new ResponseEntity<>(dashboard, HttpStatus.OK);
    }
    
}
