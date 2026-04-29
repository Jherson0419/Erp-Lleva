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

@Controller
public class PassengerController {

	private final ProfileRepository profileRepository;

	public PassengerController(ProfileRepository profileRepository) {
		this.profileRepository = profileRepository;
	}

	@GetMapping("/passengers")
	public String passengers(Model model) {
		List<Profile> passengers = profileRepository.findByRole("client");
		model.addAttribute("passengers", passengers);
		return "passengers";
	}

	@GetMapping("/passengers/{id}")
	public String passengerDetail(@PathVariable UUID id, Model model) {
		Profile profile = profileRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
		if (!"client".equals(profile.getRole())) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND);
		}
		model.addAttribute("passenger", profile);
		return "passenger-detail";
	}

	@PostMapping("/passengers/toggle-ban/{id}")
	public String toggleBan(@PathVariable UUID id) {
		Profile profile = profileRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
		if (!"client".equals(profile.getRole())) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND);
		}
		profile.setIsBanned(!Boolean.TRUE.equals(profile.getIsBanned()));
		profileRepository.save(profile);
		return "redirect:/passengers";
	}
}
