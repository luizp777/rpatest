package com.nexum.rpatest.repository;

import com.nexum.rpatest.domain.ExecutionLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExecutionLogRepository extends JpaRepository<ExecutionLog, Long> { }
