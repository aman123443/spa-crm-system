package com.example.crm.service.impl;



import com.example.crm.entity.dtos.NotificationDto;
import com.example.crm.entity.Notification;
import com.example.crm.util.enums.NotificationType;
import com.example.crm.mappers.NotificationMapper;
import com.example.crm.repository.NotificationRepository;
import com.example.crm.service.NotificationService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationServiceImpl implements NotificationService {

    private final NotificationRepository notificationRepository;
    private final NotificationMapper notificationMapper;

    // ─────────────────────────────────────────────────────────────
    // CREATE
    // ─────────────────────────────────────────────────────────────

    /**
     * Save notification asynchronously (non-blocking).
     */
    @Override
    @Async
    public void saveNotification(String userId, String message,
                                 NotificationType type, UUID referenceId) {
        try {
            Notification notification = Notification.builder()
                    .userId(userId)
                    .message(message)
                    .type(type)
                    .referenceId(referenceId)
                    .isRead(false)
                    .build();

            notificationRepository.save(notification);

            log.debug("Notification saved | userId={} | type={}", userId, type);

        } catch (Exception e) {
            log.error("Failed to save notification | userId={}", userId, e);
        }
    }

    /**
     * Overloaded method (without referenceId)
     */
    @Override
    public void saveNotification(String userId, String message, NotificationType type) {
        // NOTE: This call will be synchronous (Spring limitation)
        saveNotification(userId, message, type, null);
    }

    // ─────────────────────────────────────────────────────────────
    // READ
    // ─────────────────────────────────────────────────────────────

    @Override
    @Transactional(readOnly = true)
    public List<NotificationDto.Response> getNotificationsByUser(String userId) {

        List<Notification> notifications =
                notificationRepository.findByUserIdOrderByCreatedAtDesc(userId);

        return notificationMapper.toResponseList(notifications);
    }

    @Override
    @Transactional(readOnly = true)
    public List<NotificationDto.Response> getUnreadNotifications(String userId) {

        List<Notification> notifications =
                notificationRepository.findByUserIdAndIsReadFalseOrderByCreatedAtDesc(userId);

        return notificationMapper.toResponseList(notifications);
    }

    @Override
    @Transactional(readOnly = true)
    public NotificationDto.UnreadCountResponse getUnreadCount(String userId) {

        long count = notificationRepository.countByUserIdAndIsReadFalse(userId);

        return NotificationDto.UnreadCountResponse.builder()
                .userId(userId)
                .unreadCount(count)
                .build();
    }

    // ─────────────────────────────────────────────────────────────
    // UPDATE (MARK AS READ)
    // ─────────────────────────────────────────────────────────────

    @Override
    @Transactional
    public void markAsRead(UUID notificationId) {

        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() ->
                        new EntityNotFoundException("Notification not found: " + notificationId)
                );

        // No need to call save() → JPA auto flush
        notification.setIsRead(true);

        log.debug("Notification marked as read | id={}", notificationId);
    }

    @Override
    @Transactional
    public void markAllAsRead(String userId) {

        int updatedCount = notificationRepository.markAllAsRead(userId);

        log.info("Marked {} notifications as read | userId={}", updatedCount, userId);
    }
}