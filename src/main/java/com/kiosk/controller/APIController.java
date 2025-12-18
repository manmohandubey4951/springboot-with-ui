package com.kiosk.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.kiosk.dto.DashboardResponseDTO;
import com.kiosk.dto.EmployeeLookup;
import com.kiosk.dto.MainResponse;
import com.kiosk.entity.VisitorCheckin;
import com.kiosk.repository.VisitorCheckinRepo;
import com.kiosk.service.ExternalApiService;
import com.kiosk.service.VisitorCheckinService;

import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

@RestController
@CrossOrigin(origins = "*") // or restrict to your origin
@RequestMapping("/api")
@RequiredArgsConstructor
public class APIController {

	private final VisitorCheckinService service;
	private final VisitorCheckinRepo repo;
	private final ExternalApiService externalApiService;


	@PostMapping("/checkin")
	public VisitorCheckin saveCheckin(@RequestBody VisitorCheckin visitor) {
		visitor.setCheckinTime(LocalDateTime.now());
		return service.save(visitor);
	}

	// Return only active (not yet checked out) visitors
	@GetMapping("/checkins/active")
	public List<VisitorCheckin> getActiveCheckins() {
		return service.findActiveVisitors();
	}

	// checkout by id (returns updated visitor)
	@PostMapping("/checkouts/{id}")
	public VisitorCheckin checkout(@PathVariable("id") Long id) {
		return service.checkout(id);
	}

	@GetMapping("/dashboard")
	public Map<String, Object> getDashboardStats() {
		Map<String, Object> map = new HashMap<>();

		long checkedInCount = repo.countByCheckedOutFalse();
		long totalVisitors = repo.count(); // all records ever
		LocalDateTime lastCheckIn = repo.findTopByOrderByCheckinTimeDesc()
				.map(VisitorCheckin::getCheckinTime)
				.orElse(null);

		map.put("checkedIn", checkedInCount);
		map.put("totalVisitors", totalVisitors);
		map.put("lastCheckIn", lastCheckIn);
		map.put("preReg", 0); // If you want backend later

		return map;
	}

	@GetMapping("/history")
	public List<VisitorCheckin> getHistory(
			@RequestParam(required = false) String start,
			@RequestParam(required = false) String end
			) {
		if (start != null && end != null) {
			LocalDateTime s = LocalDate.parse(start).atStartOfDay();
			LocalDateTime e = LocalDate.parse(end).atTime(23, 59, 59);

			return repo.findByCheckoutTimeBetweenOrderByCheckoutTimeDesc(s, e);
		}

		// default: all history ordered newest first
		return repo.findByCheckedOutTrueOrderByCheckoutTimeDesc();
	}

	@GetMapping("visitors/unique")
	public List<VisitorCheckin> getUniqueVisitors() {
		List<VisitorCheckin> all = repo.findAll();

		Map<String, VisitorCheckin> map = new LinkedHashMap<>();

		// Deduplicate by email
		for (VisitorCheckin v : all) {
			if (v.getEmail() != null && !map.containsKey(v.getEmail())) {
				map.put(v.getEmail(), v);
			}
		}

		// Sort by last check-in descending
		return map.values().stream()
				.sorted(Comparator.comparing(VisitorCheckin::getCheckinTime).reversed())
				.collect(Collectors.toList());
	}

	@GetMapping("/checkin/{id}")
	public VisitorCheckin getVisitor(@PathVariable Long id) {
		return repo.findById(id).orElse(null);
	}


	@GetMapping("/employeeLookup")
	public Mono<MainResponse> employeeLookup() {
		return externalApiService.fetchEmployeeData();
	}

	@GetMapping("/visitors")
	public Mono<DashboardResponseDTO> visitors() {
		return externalApiService.fetchVisitors();
	}

	@GetMapping("/employeeDetails")
	public Mono<List<EmployeeLookup>> getEmployeeDetails() {
		return externalApiService.getEmployeesLookup();
	}

}
