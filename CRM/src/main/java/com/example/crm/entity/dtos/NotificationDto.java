package com.example.crm.entity.dtos;


import com.example.crm.util.enums.NotificationType;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

public class NotificationDto {

    // ── Response DTO (returned to client) ────────────────────────────────
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class Response {
        private UUID id;
        private String userId;
        private String message;
        private NotificationType type;
        private UUID referenceId;
        private Boolean isRead;
        private LocalDateTime createdAt;
    }

    // ── Unread count (for badge in mobile/web UI) ─────────────────────────
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class UnreadCountResponse {
        private String userId;
        private long unreadCount;
    }
}
