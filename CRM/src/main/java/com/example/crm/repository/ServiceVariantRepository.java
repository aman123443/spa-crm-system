package com.example.crm.repository;

import com.example.crm.entity.ServiceVariant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;
@Repository
public interface ServiceVariantRepository extends JpaRepository<ServiceVariant, UUID> {
    List<ServiceVariant> findBySpaServiceId(UUID spaServiceId);

    List<ServiceVariant> findBySpaServiceIdAndIsActive(UUID spaServiceId, Boolean isActive);
}
