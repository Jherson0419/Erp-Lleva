package com.lleva.erp.controllers;

import com.lleva.erp.models.Profile;
import com.lleva.erp.repositories.ProfileRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Controller
public class DriverController {

	private final ProfileRepository profileRepository;

	public DriverController(ProfileRepository profileRepository) {
		this.profileRepository = profileRepository;
	}

	@GetMapping("/drivers/{id}")
	public String driverProfile(@PathVariable UUID id, Model model) {
		Profile profile = profileRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
		model.addAttribute("profile", profile);
		return "driver-profile";
	}

	@GetMapping("/drivers")
	public String drivers(Model model) {
		List<Profile> allDrivers = profileRepository.findForFleetDashboard();

		List<Profile> bannedDrivers = allDrivers.stream()
				.filter(d -> Boolean.TRUE.equals(d.getIsBanned()))
				.collect(Collectors.toList());

		List<Profile> pendingDrivers = allDrivers.stream()
				.filter(d -> !Boolean.TRUE.equals(d.getIsBanned()))
				.filter(d -> !Boolean.TRUE.equals(d.getIsApproved()))
				.collect(Collectors.toList());

		List<Profile> activeDrivers = allDrivers.stream()
				.filter(d -> Boolean.TRUE.equals(d.getIsApproved()))
				.filter(d -> !Boolean.TRUE.equals(d.getIsBanned()))
				.collect(Collectors.toList());

		model.addAttribute("activeDrivers", activeDrivers);
		model.addAttribute("pendingDrivers", pendingDrivers);
		model.addAttribute("bannedDrivers", bannedDrivers);
		return "drivers";
	}

	@PostMapping("/drivers/approve/{id}")
	public String approve(@PathVariable UUID id) {
		Profile profile = profileRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
		profile.setIsApproved(true);
		profileRepository.save(profile);
		return "redirect:/drivers";
	}

	@PostMapping("/drivers/toggle-ban/{id}")
	public String toggleBan(@PathVariable UUID id) {
		Profile profile = profileRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
		profile.setIsBanned(!Boolean.TRUE.equals(profile.getIsBanned()));
		profileRepository.save(profile);
		return "redirect:/drivers";
	}
}
