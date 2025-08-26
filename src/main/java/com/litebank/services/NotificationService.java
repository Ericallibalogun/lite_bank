package com.litebank.services;

import com.litebank.dtos.EmailNotificationRequest;
import com.litebank.dtos.EmailNotificationResponse;
import org.springframework.stereotype.Service;

@Service
public interface NotificationService {
    EmailNotificationResponse notifyBy(EmailNotificationRequest notificationRequest);
}
