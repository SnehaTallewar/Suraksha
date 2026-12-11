
package com.suraksha.Suraksha.controller;

import java.util.Map;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.suraksha.Suraksha.model.Users;
import com.suraksha.Suraksha.service.UserService;
import com.suraksha.Suraksha.service.PoliceStationService;

@Controller
public class PoliceStationController {

    @Autowired
    private UserService userService;

    @Autowired
    private PoliceStationService policeStationService;

    @GetMapping("/emergency-services")
    public String showNearbyPolicePage(HttpSession session) {
        Integer userId = (Integer) session.getAttribute("userId");

        if (userId == null) {
            return "redirect:/login";
        }

        return "emergency-services";
    }

    @GetMapping("/api/emergency-services")
    @ResponseBody
    public ResponseEntity<?> getNearbyPolice(HttpSession session) {
        Integer userId = (Integer) session.getAttribute("userId");

        if (userId == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error",
                            "Your session has expired. Please log in again."));
        }

        Users user = userService.getUserById(userId);

        if (user == null
                || user.getCurrent_lat() == null
                || user.getCurrent_long() == null) {
            return ResponseEntity.badRequest()
                    .body(Map.of("error",
                            "No saved location found. Please share your location from the dashboard first."));
        }

        try {
            return ResponseEntity.ok(
                    policeStationService.findNearbyPoliceStations(
                            user.getCurrent_lat(),
                            user.getCurrent_long()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_GATEWAY)
                    .body(Map.of("error",
                            "Unable to retrieve police stations right now. Please try again."));
        }
    }
}
