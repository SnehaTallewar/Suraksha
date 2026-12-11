
package com.suraksha.Suraksha.controller;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.suraksha.Suraksha.model.IncidentReport;
import com.suraksha.Suraksha.service.IncidentReportService;

@Controller
public class IncidentReportController {

    @Autowired
    private IncidentReportService incidentReportService;

    @GetMapping("/report-incident")
    public String showReportForm(HttpSession session, Model model) {
        Integer userId = (Integer) session.getAttribute("userId");

        if (userId == null) {
            return "redirect:/login";
        }

        model.addAttribute("incidentTypes", List.of(
                "Harassment",
                "Stalking",
                "Theft",
                "Physical Assault",
                "Verbal Abuse",
                "Suspicious Activity",
                "Unsafe Area",
                "Other"
        ));

        return "report-incident";
    }

    @PostMapping("/report-incident")
    public String submitReport(
            @RequestParam String incidentType,
            @RequestParam(required = false) String description,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
            LocalDateTime incidentTime,
            @RequestParam Double incidentLat,
            @RequestParam Double incidentLong,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        Integer userId = (Integer) session.getAttribute("userId");

        if (userId == null) {
            return "redirect:/login";
        }

        try {
            IncidentReport report = new IncidentReport();

            report.setIncidentType(incidentType);
            report.setDescription(description);
            report.setIncidentTime(incidentTime);
            report.setIncidentLat(incidentLat);
            report.setIncidentLong(incidentLong);

            incidentReportService.submitReport(report, userId);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Your incident report has been submitted for review."
            );

            return "redirect:/report-incident";

        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute(
                    "errorMessage", e.getMessage()
            );
            return "redirect:/report-incident";

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    "We couldn't submit your report. Please try again."
            );
            return "redirect:/report-incident";
        }
    }
}
