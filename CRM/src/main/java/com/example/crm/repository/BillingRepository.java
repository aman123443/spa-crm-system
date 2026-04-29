package com.example.crm.repository;

import com.example.crm.entity.Billing;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
@Repository
public interface BillingRepository extends JpaRepository<Billing, UUID> {
    List<Billing> findByCustomerId(UUID customerId);

    @Query("SELECT COALESCE(SUM(b.finalAmount), 0) FROM Billing b WHERE b.paymentStatus = 'PAID'")
    BigDecimal getTotalRevenue();

    @Query("SELECT COALESCE(SUM(b.finalAmount), 0) FROM Billing b WHERE b.billingDate = :date AND b.paymentStatus = 'PAID'")
    BigDecimal getRevenueByDate(LocalDate date);
}
