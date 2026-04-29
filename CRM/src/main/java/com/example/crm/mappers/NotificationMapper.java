package com.example.crm.mappers;

import com.example.crm.entity.Notification;
import com.example.crm.entity.dtos.NotificationDto;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class NotificationMapper {

    // Entity → DTO
    public NotificationDto.Response toResponse(Notification n) {
        if (n == null) return null;

        return NotificationDto.Response.builder()
                .id(n.getId())
                .userId(n.getUserId())
                .message(n.getMessage())
                .type(n.getType())
                .referenceId(n.getReferenceId())
                .isRead(n.getIsRead())
                .createdAt(n.getCreatedAt())
                .build();
    }

    // List → List
    public List<NotificationDto.Response> toResponseList(List<Notification> list) {
        if (list == null) return List.of();

        return list.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }
}