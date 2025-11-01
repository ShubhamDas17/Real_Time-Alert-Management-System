package com.smartalert.service;

import org.springframework.stereotype.Service;

@Service
public class InAppNotificationService implements NotificationService {

    @Override
    public void sendNotification(String to, String subject, String message) {
        System.out.println("[InApp] To: " + to + " | Subject: " + subject + " | Msg: " + message);
    }
}
