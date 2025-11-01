package com.smartalert.service;

import org.springframework.stereotype.Service;

@Service
public class SmsNotificationService implements NotificationService {

    @Override
    public void sendNotification(String to, String subject, String message) {
        System.out.println("[SMS] To: " + to + " | Subject: " + subject + " | Msg: " + message);
    }
}
