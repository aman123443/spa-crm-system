package com.example.crm.service;



import com.example.crm.entity.dtos.NotificationDto;

import com.example.crm.util.enums.NotificationType;;

import java.util.List;
import java.util.UUID;

public interface NotificationService {

    // Save a notification (called from AppointmentService, BillingService etc.)
    void saveNotification(String userId, String message, NotificationType type, UUID referenceId);

    // Convenience method — no referenceId needed
    void saveNotification(String userId, String message, NotificationType type);

    // Get all notifications for a user
    List<NotificationDto.Response> getNotificationsByUser(String userId);

    // Get only unread notifications
    List<NotificationDto.Response> getUnreadNotifications(String userId);

    // Get unread count (for badge in app)
    NotificationDto.UnreadCountResponse getUnreadCount(String userId);

    // Mark a single notification as read
    void markAsRead(UUID notificationId);

    // Mark ALL notifications as read for a user
    void markAllAsRead(String userId);
}