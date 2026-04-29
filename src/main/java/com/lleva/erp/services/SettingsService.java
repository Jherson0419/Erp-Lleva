package com.lleva.erp.services;

import com.lleva.erp.models.SystemSettings;
import com.lleva.erp.repositories.SystemSettingsRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class SettingsService {

	private final SystemSettingsRepository systemSettingsRepository;

	public SettingsService(SystemSettingsRepository systemSettingsRepository) {
		this.systemSettingsRepository = systemSettingsRepository;
	}

	public SystemSettings getSettings() {
		return systemSettingsRepository.findById(SystemSettings.SINGLETON_ID)
				.orElseGet(this::createDefaultRow);
	}

	@Transactional
	public void updateSettings(SystemSettings incoming) {
		SystemSettings existing = getSettings();
		existing.setBaseFare(incoming.getBaseFare());
		existing.setCostPerKm(incoming.getCostPerKm());
		existing.setCommissionPercent(incoming.getCommissionPercent());
		existing.setMinimumTripValue(incoming.getMinimumTripValue());
		systemSettingsRepository.save(existing);
	}

	private SystemSettings createDefaultRow() {
		SystemSettings s = new SystemSettings();
		s.setId(SystemSettings.SINGLETON_ID);
		s.setBaseFare(BigDecimal.ZERO);
		s.setCostPerKm(BigDecimal.ZERO);
		s.setCommissionPercent(BigDecimal.ZERO);
		s.setMinimumTripValue(BigDecimal.ZERO);
		return systemSettingsRepository.save(s);
	}
}
