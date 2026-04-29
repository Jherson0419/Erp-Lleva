package com.lleva.erp.repositories;

import com.lleva.erp.models.SupportTicket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;

public interface SupportTicketRepository extends JpaRepository<SupportTicket, UUID> {

	@Query("SELECT t FROM SupportTicket t LEFT JOIN FETCH t.profile ORDER BY t.createdAt DESC")
	List<SupportTicket> findAllWithProfileOrderByCreatedAtDesc();
}
