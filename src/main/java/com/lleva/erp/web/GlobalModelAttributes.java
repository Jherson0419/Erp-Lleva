package com.lleva.erp.web;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class GlobalModelAttributes {

	@ModelAttribute("requestPath")
	public String requestPath(HttpServletRequest request) {
		String path = request.getServletPath();
		return path != null ? path : "";
	}
}
