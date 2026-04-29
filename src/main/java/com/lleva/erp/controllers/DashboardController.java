package com.lleva.erp.controllers;

import com.lleva.erp.services.DashboardService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Map;

@Controller
public class DashboardController {

	private final DashboardService dashboardService;

	public DashboardController(DashboardService dashboardService) {
		this.dashboardService = dashboardService;
	}

	@GetMapping("/")
	public String index(Model model) {
		Map<String, Object> stats = dashboardService.getDashboardStats();
		model.addAttribute("stats", stats);
		return "index";
	}
}
