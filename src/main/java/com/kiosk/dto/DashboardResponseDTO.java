package com.kiosk.dto;

import java.util.*;

/**
 * DTO CREATED STRICTLY FROM JSON RESPONSE
 * - No assumptions about server-side classes
 * - Safe for producer & consumer apps
 * - Same class can be copied to another project
 */
public class DashboardResponseDTO {

    public Integer pendingPackagesCount;
    public Boolean hasTenants;
    public Integer rejectedVisitors;
    public Integer signInCount;
    public Boolean isPackageDelivery;
    public String selectedDate;
    public Integer avgWaitingTime;
    public Integer avgServiceTime;
    public Boolean enableAsVisitor;
    public Integer deliveriesCount;
    public Boolean isEventCheckOutEnabled;
    public Integer checkOutCount;
    public Integer issuedTempBadgeCount;
    public String currentDateTime;
    public String selectMembersToCheckIn;
    public Boolean checkInEnable;
    public Integer totalVisitors;
    public Integer cancelledPackagesCount;
    public Integer checkInVisitors;
    public Integer totalDesksAvailable;
    public Boolean bulkChkOut;
    public Integer checkInCount;
    public String dynamicForm;
    public Boolean isCurrentDay;
    public Boolean showBadgeNumber;
    public Integer tempBadgeCount;
    public Integer noShowVisCount;
    public String sortOrder;
    public String selectedEventName;
    public String selectMembersToCheckOut;
    public Integer yetToSignInCount;
    public Boolean isEventEnabled;
    public Integer totalRecords;
    public Boolean checkOutEnable;
    public String asOnDate;
    public Integer nonConfirmedVisitors;
    public Integer totalDesksReserved;
    public Integer pickedUpPackagesCount;
    public Integer allCount;
    public Integer yetToCheckIn;
    public Boolean bulkChkIn;
    public String showFooter;
    public Integer autoCheckedOutCount;

    public DashboardVisData dashboardVisData;

    public List<Object> campusAssignLoc;

    public String asOnTime;
    public Integer noShowCount;
    public Integer preRegVisitors;
    public Boolean tempBadge;
    public Integer returnedTempBadgeCount;
    public Integer autoRefresh;
    public Boolean noShowBtn;
    public Integer checkOutVisitors;
    public Integer totalDesks;
    public String sortColumn;
    public Integer notCheckedOut;
    public Boolean isBadgeEnabled;
    public Integer expiredTempBadgeCount;
    public Boolean isVisitorEnabled;
    public Boolean isCurrentDate;

    // ================= INNER CLASSES =================

    public static class DashboardVisData {
    public Integer code;
    public Object message;
    public Object registrationNumber;
    public Object appointmentId;
    public Heading heading;
    public List<VisitorData> data;

    public DispColFormFieldMap dispColFormFieldMap;

    public EditorClass editorClass;
    public SortCol sortCol;
    public Boolean showNextBtn;
    public Boolean showPrevBtn;
    public Object showMessage;
    public Object noOfRecords;
}
    

    public static class Heading {
        public String displayColumn1;
        public String displayColumn2;
        public String displayColumn3;
        public String displayColumn5;
        public String displayColumn6;
        public String displayColumn7;
        public String displayColumn8;
        public String displayColumn10;
    }

    public static class VisitorData {
        public String hasTenants;
        public Boolean showCheckIOButton;
        public String imagePath;
        public Integer sponsorId;
        public Object emailId;
        public String badgeNumber;
        public String displayColumn1;
        public String displayColumn2;
        public String vlName;
        public String displayColumn3;
        public String displayColumn5;
        public String displayColumn6;
        public String displayColumn7;
        public Boolean checkInEnable;
        public String photoidVerification;
        public String btnTxt;
        public String providerLocationId;
        public String memFieldId;
        public Integer formTypeId;
        public Boolean isCheckOutTimeExceed;
        public Boolean showRejectBtn;
        public String visitType;
        public String checkIOTime;
        public Boolean showCheckbox;
        public String watchListReason;
        public Integer appointmentId;
        public String sortOrder;
        public Object missingFieldLabels;
        public Object aptSubStatus;
        public Boolean checkOutEnable;
        public String vfName;
        public String checkIOStatus;
        public String memberName;
        public String displayColumn10;
        public String badgeTemplateId;
        public String visitorNotes;
        public Boolean chkMandatoryFields;
        public Object missingFieldNames;
        public Boolean showProfile;
        public String btnClass;
        public String appointmentStatus;
        public String checkInTime;
        public String displayColumn8;
        public Boolean overNightVisit;
        public String isPreferred;
        public Integer memFieldValueId;
        public String sortColumn;
        public Boolean showSponsorLink;
        public String lastCheckInTime;
        public String memberType;
        public String isWatchList;
        public String watchVIPLabel;
        public Integer memId;
    }

    public static class EditorClass {
        public String displayColumn3Class;
        public String displayColumn10Class;
        public String displayColumn2Class;
        public String displayColumn6Class;
        public String displayColumn7Class;
        public String displayColumn1Class;
        public String displayColumn5Class;
        public String displayColumn8Class;
    }

    public static class SortCol {
        public Boolean displayColumn2sort;
        public Boolean displayColumn7sort;
        public Boolean displayColumn8sort;
        public Boolean displayColumn5sort;
        public Boolean displayColumn1sort;
        public Boolean displayColumn6sort;
        public Boolean displayColumn3sort;
        public Boolean displayColumn10sort;
    }


    public static class DispColFormFieldMap {
        public String firstName;
        public String lastName;
        public String registrationNumber;
        public String appointmentStatus;
        public String sponsorName;
        public String formTypeId;
        public String startTime;
        public String visitorComments;
    }

}
