package com.smartalert.controller;

import com.smartalert.entity.Alert;
import com.smartalert.service.AlertService;
import com.smartalert.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alerts")
public class AlertController {

    @Autowired
    private AlertService alertService;

    @Autowired
    private JwtUtil jwtUtil;

    // ✅ Create Alert (Protected)
    @PostMapping
    public ResponseEntity<Alert> createAlert(@RequestHeader("Authorization") String token,
                                             @RequestBody Alert alert) {
        if (token == null || !jwtUtil.validateToken(token.replace("Bearer ", ""))) {
            return ResponseEntity.status(401).build();
        }

        Alert saved = alertService.createAlert(alert);
        return ResponseEntity.ok(saved);
    }

    // ✅ Get All Alerts
    @GetMapping
    public ResponseEntity<List<Alert>> getAlerts() {
        return ResponseEntity.ok(alertService.getAllAlerts());
    }
}
