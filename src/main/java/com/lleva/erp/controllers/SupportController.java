package com.lleva.erp.controllers;

import com.lleva.erp.models.SupportTicket;
import com.lleva.erp.repositories.SupportTicketRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Controller
public class SupportController {

	private final SupportTicketRepository supportTicketRepository;

	public SupportController(SupportTicketRepository supportTicketRepository) {
		this.supportTicketRepository = supportTicketRepository;
	}

	@GetMapping("/support")
	public String support(Model model) {
		List<SupportTicket> all = supportTicketRepository.findAllWithProfileOrderByCreatedAtDesc();
		List<SupportTicket> openTickets = new ArrayList<>();
		List<SupportTicket> resolvedTickets = new ArrayList<>();
		for (SupportTicket t : all) {
			if (isResolved(t)) {
				resolvedTickets.add(t);
			} else {
				openTickets.add(t);
			}
		}
		model.addAttribute("openTickets", openTickets);
		model.addAttribute("resolvedTickets", resolvedTickets);
		return "support";
	}

	@GetMapping("/support/{id}")
	public String ticketDetail(@PathVariable UUID id, Model model) {
		SupportTicket ticket = supportTicketRepository.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
		if (ticket.getProfile() != null) {
			ticket.getProfile().getFullName();
		}
		model.addAttribute("ticket", ticket);
		return "support-detail";
	}

	private static boolean isResolved(SupportTicket t) {
		String s = t.getStatus();
		if (s == null) {
			return false;
		}
		String u = s.toUpperCase();
		return u.contains("RESUELTO") || u.equals("CLOSED") || u.equals("CERRADO");
	}
}
