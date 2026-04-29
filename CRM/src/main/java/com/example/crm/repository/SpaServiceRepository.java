package com.example.crm.repository;



import com.example.crm.entity.SpaService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface SpaServiceRepository extends JpaRepository<SpaService,UUID> {

    List<SpaService> findByIsActive(Boolean isActive);

    boolean existsByNameIgnoreCase(String name);
}