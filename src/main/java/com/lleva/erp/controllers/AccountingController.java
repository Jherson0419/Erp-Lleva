package com.lleva.erp.controllers;

import com.lleva.erp.models.Profile;
import com.lleva.erp.repositories.ProfileRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.math.BigDecimal;
import java.util.List;

@Controller
public class AccountingController {

	private final ProfileRepository profileRepository;

	public AccountingController(ProfileRepository profileRepository) {
		this.profileRepository = profileRepository;
	}

	@GetMapping("/accounting")
	public String accounting(Model model) {
		List<Profile> drivers = profileRepository.findByRoleOrderByWalletBalanceAsc("driver");

		BigDecimal totalAccountsReceivable = BigDecimal.ZERO;
		long driversInDebt = 0;
		for (Profile p : drivers) {
			BigDecimal b = p.getWalletBalance() != null ? p.getWalletBalance() : BigDecimal.ZERO;
			if (b.compareTo(BigDecimal.ZERO) < 0) {
				driversInDebt++;
				totalAccountsReceivable = totalAccountsReceivable.add(b.negate());
			}
		}

		model.addAttribute("drivers", drivers);
		model.addAttribute("totalAccountsReceivable", totalAccountsReceivable);
		model.addAttribute("driversInDebt", driversInDebt);
		return "accounting";
	}
}
