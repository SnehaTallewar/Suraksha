
package com.suraksha.Suraksha.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.suraksha.Suraksha.model.IncidentReport;
import com.suraksha.Suraksha.repository.IncidentReportRepository;

@Service
public class IncidentReportService {

    private final IncidentReportRepository repository;

    public IncidentReportService(
            IncidentReportRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public IncidentReport submitReport(
            IncidentReport report, Integer userId) {

        if (userId == null) {
            throw new IllegalArgumentException(
                    "Please log in before submitting a report.");
        }

        if (report.getIncidentType() == null
                || report.getIncidentType().isBlank()) {
            throw new IllegalArgumentException(
                    "Please select an incident type.");
        }

        if (report.getIncidentLat() == null
                || report.getIncidentLong() == null
                || report.getIncidentLat() < -90
                || report.getIncidentLat() > 90
                || report.getIncidentLong() < -180
                || report.getIncidentLong() > 180) {
            throw new IllegalArgumentException(
                    "Please select a valid incident location.");
        }

        report.setUserId(userId);
        report.setReviewStatus("PENDING");
        report.setReportedAt(null);

        return repository.save(report);
    }

    public List<IncidentReport> getReportsByUser(
            Integer userId) {
        return repository.findByUserIdOrderByReportedAtDesc(
                userId);
    }
    public List<IncidentReport> getApprovedReports() {
        return repository.findByReviewStatusOrderByReportedAtDesc("APPROVED");
    }

    public List<IncidentReport> getAllReports() {
        return repository.findAll()
                .stream()
                .sorted((a, b) -> b.getReportedAt().compareTo(a.getReportedAt()))
                .toList();
    }
}
