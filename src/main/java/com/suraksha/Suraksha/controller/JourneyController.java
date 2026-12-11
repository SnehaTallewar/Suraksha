package com.suraksha.Suraksha.controller;

import java.time.LocalDateTime;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.suraksha.Suraksha.model.journeys;
import com.suraksha.Suraksha.service.JourneyService;

import jakarta.servlet.http.HttpSession;

@Controller
public class JourneyController {
	

    @Autowired
    private JourneyService journeyService; 
    
    @GetMapping("/add-journey")
    public String showAddJourneyForm(HttpSession session) {

        Integer userId = (Integer) session.getAttribute("userId");

        if (userId == null) {
            return "redirect:/login";
        }

        return "add-journey";
    }

    @PostMapping("/add-journey")
    public String addJourney(
            @RequestParam("startLocation") String startLocation,
            @RequestParam("endLocation") String endLocation,
            @RequestParam("expectedEndTime") String expectedEndTime,
            HttpSession session) {

        Integer userId = (Integer) session.getAttribute("userId");

        if (userId == null) {
            return "redirect:/login";
        }

        LocalDateTime now = LocalDateTime.now();

        LocalDateTime expectedTime = LocalDate.now().atTime(
                java.time.LocalTime.parse(expectedEndTime)
        );

        // If the selected time has passed today, use tomorrow.
        if (!expectedTime.isAfter(now)) {
            expectedTime = expectedTime.plusDays(1);
        }

        // Save the journey before redirecting.
        journeyService.startJourney(
                userId,
                startLocation,
                endLocation,
                expectedTime
        );

        return "redirect:/journeys";
    }
   
    @GetMapping("/journeys")
    public String showJourneys(
            HttpSession session,
            Model model) {

        Integer userId = (Integer) session.getAttribute("userId");

        if (userId == null) {
            return "redirect:/login";
        }

        List<journeys> journeys =
                journeyService.getJourneysForUser(userId);

        model.addAttribute("journeys", journeys);

        return "journeys";
    }
    @PostMapping("/end-journey")
    public String endJourney(
            @RequestParam Integer journeyId,
            HttpSession session) {

        Integer userId = (Integer) session.getAttribute("userId");

        if (userId == null) {
            return "redirect:/login";
        }

        journeyService.endJourney(journeyId, userId);

        return "redirect:/journeys";
    }
   

@PostMapping("/delete-journey")
public String deleteJourney(
        @RequestParam Integer journeyId,
        HttpSession session) {

    Integer userId = (Integer) session.getAttribute("userId");

    if (userId == null) {
        return "redirect:/login";
    }

    journeyService.deleteJourney(journeyId, userId);

    return "redirect:/journeys";
}

}