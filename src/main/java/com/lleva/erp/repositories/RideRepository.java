package com.lleva.erp.repositories;

import com.lleva.erp.models.Ride;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface RideRepository extends JpaRepository<Ride, UUID> {

	long countByStatus(String status);

	List<Ride> findTop10ByOrderByCreatedAtDesc();
}
