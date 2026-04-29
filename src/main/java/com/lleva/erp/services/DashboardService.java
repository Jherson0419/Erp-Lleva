package com.lleva.erp.services;

import com.lleva.erp.repositories.ProfileRepository;
import com.lleva.erp.repositories.RideRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class DashboardService {

	private final RideRepository rideRepository;
	private final ProfileRepository profileRepository;

	public DashboardService(RideRepository rideRepository, ProfileRepository profileRepository) {
		this.rideRepository = rideRepository;
		this.profileRepository = profileRepository;
	}

	public Map<String, Object> getDashboardStats() {
		Map<String, Object> stats = new HashMap<>();
		stats.put("totalDrivers", profileRepository.countByRole("driver"));
		stats.put("totalPassengers", profileRepository.countByRole("client"));
		stats.put("totalCompletedRides", rideRepository.countByStatus("finished"));
		stats.put("recentRides", rideRepository.findTop10ByOrderByCreatedAtDesc());
		return stats;
	}
}
