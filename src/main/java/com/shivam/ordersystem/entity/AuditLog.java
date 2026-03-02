package com.shivam.ordersystem.entity;

import jakarta.persistence.*;
import lombok.Builder;

import java.time.LocalDateTime;

@Entity
@Table(name = "audit")
@Builder
public class AuditLog {
@Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    private String action;
    private Long entityId;
    private String entityType;
    private LocalDateTime timeStamp;

}
