
package com.suraksha.Suraksha.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.suraksha.Suraksha.model.IncidentReport;

public interface IncidentReportRepository
        extends JpaRepository<IncidentReport, Integer> {

    List<IncidentReport> findByUserIdOrderByReportedAtDesc(
            Integer userId);

    List<IncidentReport> findByReviewStatusOrderByReportedAtDesc(
            String reviewStatus);
}
