package com.alpsahan.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alpsahan.entity.EventLog;

public interface EventLogRepository extends JpaRepository<EventLog, Long> {

}
