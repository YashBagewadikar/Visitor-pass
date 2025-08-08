package com.visitormanagement.vpms.repositories;

import com.visitormanagement.vpms.models.VisitorPass;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VisitorPassRepository extends JpaRepository<VisitorPass, Long> {
}
