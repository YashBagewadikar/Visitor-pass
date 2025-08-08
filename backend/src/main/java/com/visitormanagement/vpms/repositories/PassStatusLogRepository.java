package com.visitormanagement.vpms.repositories;

import com.visitormanagement.vpms.models.PassStatusLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PassStatusLogRepository extends JpaRepository<PassStatusLog, Long> {
}
