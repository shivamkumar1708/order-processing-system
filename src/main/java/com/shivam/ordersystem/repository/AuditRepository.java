package com.shivam.ordersystem.repository;

import com.shivam.ordersystem.entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuditRepository extends JpaRepository<AuditLog,Long> {
}
