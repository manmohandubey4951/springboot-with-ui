package com.kiosk.dto;

import lombok.Data;

@Data
public class DashboardResponseDTO2 {

    private int pendingPackagesCount;
    private boolean hasTenants;
    private int rejectedVisitors;
    private int signInCount;
    private boolean isPackageDelivery;
    private String selectedDate;
    private int avgWaitingTime;
    private int avgServiceTime;
    private boolean enableAsVisitor;
    private int deliveriesCount;
    private boolean isEventCheckOutEnabled;
    private int checkOutCount;
    private int issuedTempBadgeCount;
    private String currentDateTime;
    private boolean checkInEnable;
    private int totalVisitors;
    private int checkInCount;
    private boolean bulkChkOut;
    private boolean bulkChkIn;
    private int autoCheckedOutCount;
    private int checkOutVisitors;
    private String sortColumn;
    private boolean isBadgeEnabled;
    private boolean isVisitorEnabled;
    private boolean isCurrentDate;

    private DashboardVisData dashboardVisData;
}

