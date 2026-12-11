
package com.suraksha.Suraksha.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.servlet.http.HttpSession;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.suraksha.Suraksha.model.journeys;
import com.suraksha.Suraksha.repository.JourneyRepository;

@RestController
public class OverdueAlertController {

    private final JourneyRepository journeyRepository;

    public OverdueAlertController(
            JourneyRepository journeyRepository) {
        this.journeyRepository = journeyRepository;
    }

    @GetMapping("/api/overdue-alerts")
    public List<Map<String, Object>> getOverdueAlerts(
            HttpSession session) {

        Integer userId = (Integer) session.getAttribute("userId");

        if (userId == null) {
            return List.of();
        }

        List<journeys> overdueJourneys =
                journeyRepository
                    .findByUser_UserIdAndJourneyStatus(
                        userId, "OVERDUE");

        return overdueJourneys.stream().map(journey -> {
            Map<String, Object> alert = new HashMap<>();

            alert.put("journeyId", journey.getJourneyId());
            alert.put("destination", journey.getEndLocation());
            alert.put("expectedArrival",
                    journey.getExpected_end_time());

            return alert;
        }).toList();
    }
}
