
package com.suraksha.Suraksha.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "incident_reports")
public class IncidentReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "incident_id")
    private Integer incidentId;

    @Column(name = "user_id", nullable = false)
    private Integer userId;

    @Column(name = "incident_type", nullable = false, length = 60)
    private String incidentType;

    @Column(name = "description")
    private String description;

    @Column(name = "incident_lat", nullable = false)
    private Double incidentLat;

    @Column(name = "incident_long", nullable = false)
    private Double incidentLong;

    @Column(name = "incident_time")
    private LocalDateTime incidentTime;

    @Column(name = "reported_at", nullable = false)
    private LocalDateTime reportedAt;

    @Column(name = "review_status", nullable = false, length = 20)
    private String reviewStatus;

    @PrePersist
    public void beforeSave() {
        if (reportedAt == null) {
            reportedAt = LocalDateTime.now();
        }
        if (reviewStatus == null) {
            reviewStatus = "PENDING";
        }
    }

    public Integer getIncidentId() {
        return incidentId;
    }

    public void setIncidentId(Integer incidentId) {
        this.incidentId = incidentId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public String getIncidentType() {
        return incidentType;
    }

    public void setIncidentType(String incidentType) {
        this.incidentType = incidentType;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getIncidentLat() {
        return incidentLat;
    }

    public void setIncidentLat(Double incidentLat) {
        this.incidentLat = incidentLat;
    }

    public Double getIncidentLong() {
        return incidentLong;
    }

    public void setIncidentLong(Double incidentLong) {
        this.incidentLong = incidentLong;
    }

    public LocalDateTime getIncidentTime() {
        return incidentTime;
    }

    public void setIncidentTime(LocalDateTime incidentTime) {
        this.incidentTime = incidentTime;
    }

    public LocalDateTime getReportedAt() {
        return reportedAt;
    }

    public void setReportedAt(LocalDateTime reportedAt) {
        this.reportedAt = reportedAt;
    }

    public String getReviewStatus() {
        return reviewStatus;
    }

    public void setReviewStatus(String reviewStatus) {
        this.reviewStatus = reviewStatus;
    }
}
