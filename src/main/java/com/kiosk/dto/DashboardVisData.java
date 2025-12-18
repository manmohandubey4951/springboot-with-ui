package com.kiosk.dto;

import java.util.List;

import lombok.Data;

@Data
public class DashboardVisData {

    private int code;
    private String message;
    private Heading heading;
    private List<VisitorData> data;
    private boolean showNextBtn;
    private boolean showPrevBtn;
}

