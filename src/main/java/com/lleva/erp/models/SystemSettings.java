package com.lleva.erp.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

@Entity
@Table(name = "system_settings")
public class SystemSettings {

	public static final long SINGLETON_ID = 1L;

	@Id
	@Column(name = "id")
	private Long id;

	@NotNull
	@DecimalMin(value = "0.0", inclusive = true, message = "No puede ser negativo")
	@Column(name = "base_fare", precision = 12, scale = 2)
	private BigDecimal baseFare;

	@NotNull
	@DecimalMin(value = "0.0", inclusive = true, message = "No puede ser negativo")
	@Column(name = "cost_per_km", precision = 12, scale = 2)
	private BigDecimal costPerKm;

	@NotNull
	@DecimalMin(value = "0.0", inclusive = true, message = "No puede ser negativo")
	@Column(name = "commission_percent", precision = 12, scale = 2)
	private BigDecimal commissionPercent;

	@NotNull
	@DecimalMin(value = "0.0", inclusive = true, message = "No puede ser negativo")
	@Column(name = "minimum_trip_value", precision = 12, scale = 2)
	private BigDecimal minimumTripValue;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public BigDecimal getBaseFare() {
		return baseFare;
	}

	public void setBaseFare(BigDecimal baseFare) {
		this.baseFare = baseFare;
	}

	public BigDecimal getCostPerKm() {
		return costPerKm;
	}

	public void setCostPerKm(BigDecimal costPerKm) {
		this.costPerKm = costPerKm;
	}

	public BigDecimal getCommissionPercent() {
		return commissionPercent;
	}

	public void setCommissionPercent(BigDecimal commissionPercent) {
		this.commissionPercent = commissionPercent;
	}

	public BigDecimal getMinimumTripValue() {
		return minimumTripValue;
	}

	public void setMinimumTripValue(BigDecimal minimumTripValue) {
		this.minimumTripValue = minimumTripValue;
	}
}
