package com.lleva.erp.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.UUID;

@Entity
@Table(name = "profiles")
public class Profile {

	@Id
	@Column(name = "id")
	private UUID id;

	@Column(name = "phone")
	private String phone;

	@Column(name = "role")
	private String role;

	@Column(name = "full_name")
	private String fullName;

	@Column(name = "created_at")
	private OffsetDateTime createdAt;

	@Column(name = "driver_rating")
	private BigDecimal driverRating;

	@Column(name = "car_plate")
	private String carPlate;

	@Column(name = "car_model")
	private String carModel;

	@Column(name = "is_approved")
	private Boolean isApproved;

	@Column(name = "is_banned")
	private Boolean isBanned;

	@Column(name = "car_year")
	private Integer carYear;

	@Column(name = "car_color")
	private String carColor;

	@Column(name = "soat_expiration")
	private LocalDate soatExpiration;

	@Column(name = "technical_review_expiration")
	private LocalDate technicalReviewExpiration;

	@Column(name = "license_category")
	private String licenseCategory;

	@Column(name = "email")
	private String email;

	@Column(name = "dni")
	private String dni;

	@Column(name = "birth_date")
	private LocalDate birthDate;

	@Column(name = "car_brand")
	private String carBrand;

	@Column(name = "license_number")
	private String licenseNumber;

	@Column(name = "property_card_expiration")
	private LocalDate propertyCardExpiration;

	@Column(name = "dni_front_url")
	private String dniFrontUrl;

	@Column(name = "dni_back_url")
	private String dniBackUrl;

	@Column(name = "license_url")
	private String licenseUrl;

	@Column(name = "soat_url")
	private String soatUrl;

	@Column(name = "property_card_url")
	private String propertyCardUrl;

	@Column(name = "profile_pic_url")
	private String profilePicUrl;

	@Column(name = "is_driver_applicant")
	private Boolean isDriverApplicant;

	@Column(name = "wallet_balance")
	private BigDecimal walletBalance;

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public OffsetDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(OffsetDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public BigDecimal getDriverRating() {
		return driverRating;
	}

	public void setDriverRating(BigDecimal driverRating) {
		this.driverRating = driverRating;
	}

	public String getCarPlate() {
		return carPlate;
	}

	public void setCarPlate(String carPlate) {
		this.carPlate = carPlate;
	}

	public String getCarModel() {
		return carModel;
	}

	public void setCarModel(String carModel) {
		this.carModel = carModel;
	}

	public Boolean getIsApproved() {
		return isApproved;
	}

	public void setIsApproved(Boolean isApproved) {
		this.isApproved = isApproved;
	}

	public Boolean getIsBanned() {
		return isBanned;
	}

	public void setIsBanned(Boolean isBanned) {
		this.isBanned = isBanned;
	}

	public Integer getCarYear() {
		return carYear;
	}

	public void setCarYear(Integer carYear) {
		this.carYear = carYear;
	}

	public String getCarColor() {
		return carColor;
	}

	public void setCarColor(String carColor) {
		this.carColor = carColor;
	}

	public LocalDate getSoatExpiration() {
		return soatExpiration;
	}

	public void setSoatExpiration(LocalDate soatExpiration) {
		this.soatExpiration = soatExpiration;
	}

	public LocalDate getTechnicalReviewExpiration() {
		return technicalReviewExpiration;
	}

	public void setTechnicalReviewExpiration(LocalDate technicalReviewExpiration) {
		this.technicalReviewExpiration = technicalReviewExpiration;
	}

	public String getLicenseCategory() {
		return licenseCategory;
	}

	public void setLicenseCategory(String licenseCategory) {
		this.licenseCategory = licenseCategory;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public LocalDate getBirthDate() {
		return birthDate;
	}

	public void setBirthDate(LocalDate birthDate) {
		this.birthDate = birthDate;
	}

	public String getCarBrand() {
		return carBrand;
	}

	public void setCarBrand(String carBrand) {
		this.carBrand = carBrand;
	}

	public String getLicenseNumber() {
		return licenseNumber;
	}

	public void setLicenseNumber(String licenseNumber) {
		this.licenseNumber = licenseNumber;
	}

	public LocalDate getPropertyCardExpiration() {
		return propertyCardExpiration;
	}

	public void setPropertyCardExpiration(LocalDate propertyCardExpiration) {
		this.propertyCardExpiration = propertyCardExpiration;
	}

	public String getDniFrontUrl() {
		return dniFrontUrl;
	}

	public void setDniFrontUrl(String dniFrontUrl) {
		this.dniFrontUrl = dniFrontUrl;
	}

	public String getDniBackUrl() {
		return dniBackUrl;
	}

	public void setDniBackUrl(String dniBackUrl) {
		this.dniBackUrl = dniBackUrl;
	}

	public String getLicenseUrl() {
		return licenseUrl;
	}

	public void setLicenseUrl(String licenseUrl) {
		this.licenseUrl = licenseUrl;
	}

	public String getSoatUrl() {
		return soatUrl;
	}

	public void setSoatUrl(String soatUrl) {
		this.soatUrl = soatUrl;
	}

	public String getPropertyCardUrl() {
		return propertyCardUrl;
	}

	public void setPropertyCardUrl(String propertyCardUrl) {
		this.propertyCardUrl = propertyCardUrl;
	}

	public String getProfilePicUrl() {
		return profilePicUrl;
	}

	public void setProfilePicUrl(String profilePicUrl) {
		this.profilePicUrl = profilePicUrl;
	}

	public Boolean getIsDriverApplicant() {
		return isDriverApplicant;
	}

	public void setIsDriverApplicant(Boolean isDriverApplicant) {
		this.isDriverApplicant = isDriverApplicant;
	}

	public BigDecimal getWalletBalance() {
		return walletBalance;
	}

	public void setWalletBalance(BigDecimal walletBalance) {
		this.walletBalance = walletBalance;
	}
}
