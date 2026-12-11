
package com.suraksha.Suraksha.service;

import java.time.LocalDateTime;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.suraksha.Suraksha.model.journeys;
import com.suraksha.Suraksha.model.trustedContacts;
import com.suraksha.Suraksha.repository.JourneyRepository;
import com.suraksha.Suraksha.repository.TrustedRepository;

@Component
public class OverdueScheduler {

    private static final Logger log =
            LoggerFactory.getLogger(OverdueScheduler.class);

    private final JourneyRepository journeyRepository;
    private final TrustedRepository contactsRepository;
    private final TextBeeService textBeeService;

    public OverdueScheduler(
            JourneyRepository journeyRepository,
            TrustedRepository contactsRepository,
            TextBeeService textBeeService) {
        this.journeyRepository = journeyRepository;
        this.contactsRepository = contactsRepository;
        this.textBeeService = textBeeService;
    }

    @Scheduled(fixedRate = 60000)
    
    public void checkOverdueJourneys() {
    	log.info("OverdueScheduler is running");
        List<journeys> expired =
                journeyRepository.findExpiredJourneys(LocalDateTime.now());
        log.info("Expired journeys found: {}", expired.size());

        for (journeys journey : expired) {
            journey.setJourneyStatus("OVERDUE");
            journeyRepository.save(journey);

            log.info("Journey {} marked OVERDUE",
                    journey.getJourneyId());
        }

        List<journeys> pending =
                journeyRepository
                    .findByJourneyStatusAndOverdueAlertSentFalse("OVERDUE");

        for (journeys journey : pending) {
            List<trustedContacts> contacts =
                    contactsRepository.findByUser(journey.getUser());

            if (contacts.isEmpty()) {
                log.warn("No trusted contacts for journey {}",
                        journey.getJourneyId());
                continue;
            }

            String message =
                    "SURAKSHA SAFETY ALERT: A journey is overdue. "
                    + "Destination: " + journey.getEndLocation()
                    + ". Expected arrival: "
                    + journey.getExpected_end_time()
                    + ". Please try to contact the traveller.";

            boolean allSent = true;

            for (trustedContacts contact : contacts) {
                try {
                    textBeeService.sendSms(
                            contact.getContact_phone(), message);
                } catch (Exception e) {
                    allSent = false;
                    log.error("SMS failed for journey {}",
                            journey.getJourneyId(), e);
                }
            }

            if (allSent) {
                journey.setOverdueAlertSent(true);
                journeyRepository.save(journey);

                log.info("Overdue alerts processed for journey {}",
                        journey.getJourneyId());
            }
        }
    }
}
