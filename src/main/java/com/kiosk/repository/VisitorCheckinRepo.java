package com.kiosk.repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.kiosk.entity.VisitorCheckin;

public interface VisitorCheckinRepo extends JpaRepository<VisitorCheckin, Long> {
	
	 // returns visitors who haven't been checked out
    List<VisitorCheckin> findByCheckedOutFalseOrderByCheckinTimeDesc();
    long countByCheckedOutFalse();

    Optional<VisitorCheckin> findTopByOrderByCheckinTimeDesc();
    
    List<VisitorCheckin> findByCheckedOutTrueOrderByCheckoutTimeDesc();

    List<VisitorCheckin> findByCheckoutTimeBetweenOrderByCheckoutTimeDesc(
            LocalDateTime start, LocalDateTime end
    );



}
