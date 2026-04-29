package com.example.crm.repository;

import com.example.crm.entity.Appointment;
import com.example.crm.util.enums.AppointmentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, UUID> {

    List<Appointment> findByAppointmentDate(LocalDate date);

    List<Appointment> findByEmployeeId(UUID employeeId);

    long countByAppointmentDate(LocalDate date);

    List<Appointment> findByCustomerId(UUID customerId);

    // ✅ NEW — prevent double booking same employee at same date & time
    boolean existsByEmployeeIdAndAppointmentDateAndAppointmentTime(
            UUID employeeId,
            LocalDate appointmentDate,
            LocalTime appointmentTime
    );

    @Query("""
        SELECT a FROM Appointment a
        WHERE (:date IS NULL OR a.appointmentDate = :date)
          AND (:employeeId IS NULL OR a.employee.id = :employeeId)
          AND (:status IS NULL OR a.status = :status)
        """)
    List<Appointment> searchByFilters(
            @Param("date") LocalDate date,
            @Param("employeeId") UUID employeeId,
            @Param("status") AppointmentStatus status
    );
}