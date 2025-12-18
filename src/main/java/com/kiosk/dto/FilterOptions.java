package com.kiosk.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FilterOptions {
	private String val;
    private String label;
    private String title;
    private Long optionId;
    private String value;
    private String docPath;
    private String docExtension;
    private Long ruleGroupId;
    private Boolean isLocationSelected;
    private Long regionId;
    private String shortDescritpion;
    private Boolean isDefault;
    private Long parentLocationId;
    private Boolean rulesGroupEngine;
    private Boolean global;
    private Boolean spRulesEngine;

}
