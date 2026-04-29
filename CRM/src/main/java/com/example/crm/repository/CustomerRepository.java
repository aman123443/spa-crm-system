package com.example.crm.repository;

// ── CustomerRepository ────────────────────────────────────────────────────────


import com.example.crm.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, UUID> {

    Optional<Customer> findByMobile(String mobile);

    boolean existsByMobile(String mobile);

    List<Customer> findByIsActive(Boolean isActive);

    List<Customer> findByNameContainingIgnoreCaseOrMobileContaining(String name, String mobile);
}
