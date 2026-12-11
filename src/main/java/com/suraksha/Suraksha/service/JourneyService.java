package com.suraksha.Suraksha.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.suraksha.Suraksha.model.journeys;
import com.suraksha.Suraksha.model.Users;
import com.suraksha.Suraksha.repository.JourneyRepository;
import com.suraksha.Suraksha.repository.UserRepository;

@Service
public class JourneyService {

    @Autowired
    private JourneyRepository journeyRepository;

    @Autowired
    private UserRepository userRepository;

    public journeys startJourney(
            Integer userId,
            String startLocation,
            String endLocation,
            LocalDateTime expectedEndTime) {

        Users owner = userRepository.findById(userId).orElseThrow();

        journeys journey = new journeys();

        journey.setStartTime(LocalDateTime.now());
        journey.setStartLocation(startLocation);
        journey.setEndLocation(endLocation);
        journey.setExpected_end_time(expectedEndTime);
        journey.setJourneyStatus("ONGOING");
        journey.setUser(owner);

        return journeyRepository.save(journey);
    }

    public List<journeys> getJourneysForUser(Integer userId) {

        Users owner = userRepository.findById(userId).orElseThrow();

        return journeyRepository.findByUser(owner);
    }


    public boolean endJourney(Integer journeyId, Integer userId) {

        // Find the logged-in user
        Users owner = userRepository.findById(userId)
                .orElseThrow();

        // Find this journey ONLY if it belongs to that user
        journeys journey = journeyRepository
                .findByJourneyIdAndUser(journeyId, owner)
                .orElse(null);

        // Journey does not exist or belongs to another user
        if (journey == null) {
            return false;
        }

        // Do not complete an already completed journey
        if ("COMPLETED".equals(journey.getJourneyStatus())) {
            return false;
        }

        // Record the actual completion time
        journey.setEndTime(LocalDateTime.now());
        journey.setJourneyStatus("COMPLETED");

        journeyRepository.save(journey);
        return true;
    }

public boolean deleteJourney(Integer journeyId, Integer userId) {
    Users owner = userRepository.findById(userId)
            .orElseThrow();

    journeys journey = journeyRepository
            .findByJourneyIdAndUser(journeyId, owner)
            .orElse(null);

    if (journey == null) {
        return false;
    }

    journeyRepository.delete(journey);
    return true;
}

}