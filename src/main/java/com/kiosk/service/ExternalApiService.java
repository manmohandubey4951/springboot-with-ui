package com.kiosk.service;

import java.util.List;

import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.kiosk.dto.DashboardResponseDTO;
import com.kiosk.dto.EmployeeLookup;
import com.kiosk.dto.MainResponse;

import reactor.core.publisher.Mono;

@Service
public class ExternalApiService {
	private static final String URL ="http://localhost:8080/visitors.oncor.com/splan-web/advStaffLookup/262147/0";

    private final WebClient webClient;
    private final AuthService authService;

    public ExternalApiService(WebClient webClient, AuthService authService) {
        this.webClient = webClient;
        this.authService = authService;
    }

    public Mono<MainResponse> fetchEmployeeData() {
        return authService.getValidToken()
                .flatMap(token ->
                        webClient.get()
                                .uri(URL+"/employeeLookup")
                                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                                .retrieve()
                                .bodyToMono(MainResponse.class)
                );
    }

    public Mono<DashboardResponseDTO> fetchVisitors() {
        return authService.getValidToken()
                .flatMap(token ->
                        webClient.get()
                                .uri(URL+"/visitors")
                                .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                                .retrieve()
                                .bodyToMono(DashboardResponseDTO.class)
                );
    }
    
    public Mono<List<EmployeeLookup>> getEmployeesLookup() {
    	String mobileNumber ="999999999";
    	return fetchEmployeeData()
    			.map(dto -> dto.getData())
    			.map(list ->
    			list.stream()
    			.map(v -> new EmployeeLookup(
    					v.getMemId(),
    					v.getFirstName(),
    					v.getLastName(),
    					v.getEmailId(),
    					mobileNumber
    					))
    			.toList()
    					);
    }
}







