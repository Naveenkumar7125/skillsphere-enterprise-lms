package com.skillsphere.notification.dto;

import com.skillsphere.notification.enums.NotificationType;
import lombok.Data;

@Data
public class NotificationRequest {
    private Long userId;
    private NotificationType type;
    private String title;
    private String message;
}
