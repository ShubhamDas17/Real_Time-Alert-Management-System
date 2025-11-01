package com.smartalert.controller;

import com.smartalert.entity.UserAlertStatus;
import com.smartalert.repository.UserAlertStatusRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserAlertStatusRepository statusRepository;

    @GetMapping("/alerts/{userId}")
    public List<UserAlertStatus> getAlertsForUser(@PathVariable Long userId) {
        return statusRepository.findByUserId(userId);
    }
}
