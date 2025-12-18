package com.kiosk.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MainResponse {
	private String headers;
    private List<ResourceInfo> data;
    private HeaderMap headerMap;
    private ColumnBeanNameMap columnBeanNameMap;
    private List<FilterOptions> filterOptions;
    private boolean liveSponsor;

}
