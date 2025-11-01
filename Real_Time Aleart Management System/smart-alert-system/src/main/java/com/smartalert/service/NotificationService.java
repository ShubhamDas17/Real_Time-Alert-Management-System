package com.smartalert.service;

public interface NotificationService {
    void sendNotification(String to, String subject, String message);
}
