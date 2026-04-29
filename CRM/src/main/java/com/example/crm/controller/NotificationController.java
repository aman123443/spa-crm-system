package com.example.crm.controller;



import com.example.crm.entity.dtos.NotificationDto;
import com.example.crm.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    // ─────────────────────────────────────────────
    // GET ALL
    // ─────────────────────────────────────────────
    // GET /api/notifications?userId=xxx
    @GetMapping
    public ResponseEntity<List<NotificationDto.Response>> getByUser(
            @RequestParam String userId) {

        if (userId == null || userId.isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(
                notificationService.getNotificationsByUser(userId)
        );
    }

    // ─────────────────────────────────────────────
    // GET UNREAD
    // ─────────────────────────────────────────────
    // GET /api/notifications/unread?userId=xxx
    @GetMapping("/unread")
    public ResponseEntity<List<NotificationDto.Response>> getUnread(
            @RequestParam String userId) {

        if (userId == null || userId.isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(
                notificationService.getUnreadNotifications(userId)
        );
    }

    // ─────────────────────────────────────────────
    // UNREAD COUNT (BADGE)
    // ─────────────────────────────────────────────
    // GET /api/notifications/unread/count?userId=xxx
    @GetMapping("/unread/count")
    public ResponseEntity<NotificationDto.UnreadCountResponse> getUnreadCount(
            @RequestParam String userId) {

        if (userId == null || userId.isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(
                notificationService.getUnreadCount(userId)
        );
    }

    // ─────────────────────────────────────────────
    // MARK SINGLE AS READ
    // ─────────────────────────────────────────────
    // PUT /api/notifications/{id}/read
    @PutMapping("/{id}/read")
    public ResponseEntity<Void> markAsRead(@PathVariable UUID id) {

        notificationService.markAsRead(id);
        return ResponseEntity.noContent().build();
    }

    // ─────────────────────────────────────────────
    // MARK ALL AS READ
    // ─────────────────────────────────────────────
    // PUT /api/notifications/read-all?userId=xxx
    @PutMapping("/read-all")
    public ResponseEntity<Void> markAllAsRead(@RequestParam String userId) {

        if (userId == null || userId.isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        notificationService.markAllAsRead(userId);
        return ResponseEntity.noContent().build();
    }
}
