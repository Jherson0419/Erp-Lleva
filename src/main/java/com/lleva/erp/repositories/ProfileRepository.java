package com.lleva.erp.repositories;

import com.lleva.erp.models.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface ProfileRepository extends JpaRepository<Profile, UUID> {

	long countByRole(String role);

	List<Profile> findByRole(String role);

	/** Conductores y postulantes (p. ej. rol client con is_driver_applicant = true). */
	@Query("SELECT p FROM Profile p WHERE p.role = 'driver' OR p.isDriverApplicant = true")
	List<Profile> findForFleetDashboard();

	@Query("SELECT p FROM Profile p WHERE p.role = :role ORDER BY COALESCE(p.walletBalance, 0) ASC")
	List<Profile> findByRoleOrderByWalletBalanceAsc(@Param("role") String role);
}
