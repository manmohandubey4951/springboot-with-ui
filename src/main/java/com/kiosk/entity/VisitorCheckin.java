package com.kiosk.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "visitor_checkin")
public class VisitorCheckin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="first_name")
    private String firstName;

    @Column(name="last_name")
    private String lastName;

    private String email;
    private String phone;

    private String reason;

    @Column(name="visit_to")
    private String visitTo;

    @Lob
    @Column(columnDefinition = "LONGTEXT")
    private String photo;    // Base64 image

    @Column(name="checkin_time")
    private LocalDateTime checkinTime;
    
    @Column(name = "checkout_time")
    private LocalDateTime checkoutTime;

    private Boolean checkedOut = false;
}
