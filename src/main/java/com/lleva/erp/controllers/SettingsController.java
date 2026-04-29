package com.lleva.erp.controllers;

import com.lleva.erp.models.SystemSettings;
import com.lleva.erp.services.SettingsService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class SettingsController {

	private final SettingsService settingsService;

	public SettingsController(SettingsService settingsService) {
		this.settingsService = settingsService;
	}

	@GetMapping("/settings")
	public String settings(Model model) {
		model.addAttribute("settings", settingsService.getSettings());
		return "settings";
	}

	@PostMapping("/settings/save")
	public String save(
			@Valid @ModelAttribute("settings") SystemSettings settings,
			BindingResult bindingResult,
			RedirectAttributes redirectAttributes) {
		if (bindingResult.hasErrors()) {
			return "settings";
		}
		settingsService.updateSettings(settings);
		redirectAttributes.addFlashAttribute("successMessage", "Cambios guardados correctamente.");
		return "redirect:/settings";
	}
}
