
package com.suraksha.Suraksha.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.suraksha.Suraksha.model.journeys;
import com.suraksha.Suraksha.model.Users;

public interface JourneyRepository extends JpaRepository<journeys, Integer> {

    List<journeys> findByUser(Users user);

    Optional<journeys> findByJourneyIdAndUser(
            int journeyId, Users user);

    @Query("SELECT j FROM journeys j " +
           "WHERE j.journeyStatus = 'ONGOING' " +
           "AND j.expected_end_time IS NOT NULL " +
           "AND j.expected_end_time <= :now")
    List<journeys> findExpiredJourneys(
            @Param("now") LocalDateTime now);

    List<journeys> findByJourneyStatusAndOverdueAlertSentFalse(
            String journeyStatus);

List<journeys> findByUser_UserIdAndJourneyStatus(
        Integer userId, String journeyStatus);

}
