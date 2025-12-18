package com.kiosk.dto;

import lombok.Data;

@Data
public class VisitorData {

    private String hasTenants;
    private boolean showCheckIOButton;
    private String imagePath;
    private Long sponsorId;
    private String badgeNumber;

    private String displayColumn1; // First Name
    private String displayColumn2; // Last Name
    private String displayColumn3; // Registration#
    private String displayColumn5; // Sponsor HTML
    private String displayColumn6; // Time
    private String displayColumn7; // Comments
    private String displayColumn8; // Visitor Type
    private String displayColumn10; // Status HTML

    private boolean checkInEnable;
    private boolean checkOutEnable;
    private String btnTxt;
    private String btnClass;

    private String checkIOTime;
    private String checkIOStatus;
    private String checkInTime;

    private boolean overNightVisit;
    private String memberType;
    private Long appointmentId;
    private Long memId;
}

