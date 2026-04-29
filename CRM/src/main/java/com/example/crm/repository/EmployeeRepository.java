package com.example.crm.repository;


import com.example.crm.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.objenesis.instantiator.util.UnsafeUtils;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, UUID> {

    Optional<Employee> findByMobile(String mobile);

    boolean existsByMobile(String mobile);

    List<Employee> findByIsActive(Boolean isActive);

    List<Employee> findByIsActiveAndIsAvailable(Boolean isActive, Boolean isAvailable);

    List<Employee> findByNameContainingIgnoreCaseOrMobileContaining(String name, String mobile);
}