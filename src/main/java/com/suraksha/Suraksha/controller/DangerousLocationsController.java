
package com.suraksha.Suraksha.controller;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.suraksha.Suraksha.model.IncidentReport;
import com.suraksha.Suraksha.service.IncidentReportService;

@Controller
public class DangerousLocationsController {

    @Autowired
    private IncidentReportService incidentReportService;

    @GetMapping("/danger-zones")
    public String showDangerZones(
            HttpSession session, Model model) {

        Integer userId = (Integer) session.getAttribute("userId");

        if (userId == null) {
            return "redirect:/login";
        }

        return "danger-zones";
    }

    @GetMapping("/api/danger-zones")
    @ResponseBody
    public ResponseEntity<?> getDangerZones(
            HttpSession session) {

        Integer userId = (Integer) session.getAttribute("userId");

        if (userId == null) {
            return ResponseEntity.status(401)
                    .body(Map.of(
                        "error",
                        "Please log in to view incident locations."
                    ));
        }

        try {
        	List<IncidentReport> reports = incidentReportService.getAllReports();

            List<Map<String, Object>> results =
                    new ArrayList<>();

            for (IncidentReport report : reports) {
                Map<String, Object> item =
                        new LinkedHashMap<>();

                item.put("incidentId", report.getIncidentId());
                item.put("incidentType", report.getIncidentType());
                item.put("latitude", report.getIncidentLat());
                item.put("longitude", report.getIncidentLong());
                item.put("incidentTime", report.getIncidentTime());
                item.put("reportedAt", report.getReportedAt());

                results.add(item);
            }

            return ResponseEntity.ok(results);

        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(Map.of(
                        "error",
                        "Unable to load incident locations right now."
                    ));
        }
    }
}
