package com.example.ex1ss8.repository;

import com.example.ex1ss8.entity.InventoryLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InventoryLogRepository
        extends JpaRepository<InventoryLog, Long> {
}