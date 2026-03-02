package com.shivam.ordersystem.service;

import com.shivam.ordersystem.entity.AuditLog;
import com.shivam.ordersystem.repository.AuditRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuditService {
 private final AuditRepository auditRepository;
    @Async
    public void logAction(String action,Long entityId,String entityType){
        AuditLog auditLog = AuditLog.builder()
                .action(action)
                .entityId(entityId)
                .entityType(entityType)
                .timeStamp(LocalDateTime.now())
                .build();

        auditRepository.save(auditLog);


    }
}
