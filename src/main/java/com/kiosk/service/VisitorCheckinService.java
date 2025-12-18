package com.kiosk.service;

import com.kiosk.entity.VisitorCheckin;
import com.kiosk.repository.VisitorCheckinRepo;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VisitorCheckinService {

    private final VisitorCheckinRepo repo;

    public VisitorCheckin save(VisitorCheckin visitor) {
        return repo.save(visitor);
    }
    
    public List<VisitorCheckin> findActiveVisitors() {
        return repo.findByCheckedOutFalseOrderByCheckinTimeDesc();
    }

    public Optional<VisitorCheckin> findById(Long id) {
        return repo.findById(id);
    }

    public VisitorCheckin checkout(Long id) {
        VisitorCheckin v = repo.findById(id).orElseThrow(() -> new RuntimeException("Visitor not found: " + id));
        v.setCheckedOut(true);
        v.setCheckoutTime(LocalDateTime.now());
        return repo.save(v);
    }
}
