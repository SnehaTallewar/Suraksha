package com.suraksha.Suraksha.model;
import java.time.LocalDateTime;
import jakarta.persistence.*;
@Entity
@Table(name = "journeys") 
public class journeys {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "journey_id")
	private int journeyId;
	@Column(name = "start_time")
    private LocalDateTime startTime;
	@Column(name = "expected_end_time")
    private LocalDateTime expected_end_time;
	@Column(name = "start_location")
	private String startLocation;
	@Column(name = "end_location") 
	private String endLocation;
	@Column(name = "journey_status")
    private String journeyStatus;
    
	public int getJourneyId() {
		return journeyId;
	}

	public void setJourneyId(int journeyId) {
		this.journeyId = journeyId;
	}

	public LocalDateTime getStartTime() {
		return startTime;
	}

	public void setStartTime(LocalDateTime startTime) {
		this.startTime = startTime;
	}

	public LocalDateTime getExpected_end_time() {
		return expected_end_time;
	}

	public void setExpected_end_time(LocalDateTime expected_end_time) {
		this.expected_end_time = expected_end_time;
	}

	public String getStartLocation() {
		return startLocation;
	}

	public void setStartLocation(String startLocation) {
		this.startLocation = startLocation;
	}

	public String getEndLocation() {
		return endLocation;
	}

	public void setEndLocation(String endLocation) {
		this.endLocation = endLocation;
	}

	public String getJourneyStatus() {
		return journeyStatus;
	}

	public void setJourneyStatus(String journeyStatus) {
		this.journeyStatus = journeyStatus;
	}

	public Users getUser() {
		return user;
	}

	public void setUser(Users user) {
		this.user = user;
	}

	@ManyToOne
    @JoinColumn(name = "user_id")
    private Users user;
	@Column(name = "end_time")
	private LocalDateTime endTime;

	public LocalDateTime getEndTime() {
	    return endTime;
	}

	public void setEndTime(LocalDateTime endTime) {
	    this.endTime = endTime;
	}

	@Column(name = "overdue_alert_sent", nullable = false)
	private boolean overdueAlertSent = false;

	public boolean isOverdueAlertSent() {
	    return overdueAlertSent;
	}

	public void setOverdueAlertSent(boolean overdueAlertSent) {
	    this.overdueAlertSent = overdueAlertSent;
	}

}