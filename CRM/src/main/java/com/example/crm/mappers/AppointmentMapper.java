package com.example.crm.mappers;

import com.example.crm.entity.Appointment;
import com.example.crm.entity.dtos.appointment.AppointmentDto;
import com.example.crm.util.enums.AppointmentStatus;
import org.springframework.stereotype.Component;

@Component
public class AppointmentMapper {

    // ✅ RESPONSE
    public AppointmentDto.Response toResponse(Appointment a) {
        if (a == null) return null;

        return AppointmentDto.Response.builder()
                .id(a.getId())

                // CUSTOMER
                .customerId(a.getCustomer() != null ? a.getCustomer().getId() : null)
                .customerName(a.getCustomer() != null ? a.getCustomer().getName() : null)
                .customerMobile(a.getCustomer() != null ? a.getCustomer().getMobile() : null)

                // EMPLOYEE (SAFE)
                .employeeId(a.getEmployee() != null ? a.getEmployee().getId() : null)
                .employeeName(a.getEmployee() != null ? a.getEmployee().getName() : null)

                // SERVICE
                .spaServiceId(a.getSpaService() != null ? a.getSpaService().getId() : null)
                .spaServiceName(a.getSpaService() != null ? a.getSpaService().getName() : null)

                .serviceVariantId(a.getServiceVariant() != null ? a.getServiceVariant().getId() : null)
                .serviceVariantName(a.getServiceVariant() != null ? a.getServiceVariant().getVariantName() : null)

                .servicePackageId(a.getServicePackage() != null ? a.getServicePackage().getId() : null)
                .servicePackageName(a.getServicePackage() != null ? a.getServicePackage().getName() : null)

                // APPOINTMENT
                .appointmentDate(a.getAppointmentDate())
                .appointmentTime(a.getAppointmentTime())
                .notes(a.getNotes())

                // STATUS
                .status(a.getStatus())

                // AUDIT
                .createdAt(a.getCreatedAt())
                .updatedAt(a.getUpdatedAt())

                .build();
    }

    // ✅ ENTITY (NO BUILDER)
    public Appointment toEntity(AppointmentDto.CreateRequest req) {
        if (req == null) return null;

        Appointment a = new Appointment();

        a.setAppointmentDate(req.getAppointmentDate());
        a.setAppointmentTime(req.getAppointmentTime());

        // default status
        a.setStatus(req.getStatus() != null ? req.getStatus() : AppointmentStatus.SCHEDULED);

        a.setNotes(req.getNotes());

        return a;
    }

    // ✅ UPDATE
    public void updateEntity(AppointmentDto.UpdateRequest req, Appointment entity) {
        if (req == null || entity == null) return;

        if (req.getAppointmentDate() != null) {
            entity.setAppointmentDate(req.getAppointmentDate());
        }

        if (req.getAppointmentTime() != null) {
            entity.setAppointmentTime(req.getAppointmentTime());
        }

        if (req.getStatus() != null) {
            entity.setStatus(req.getStatus());
        }

        if (req.getNotes() != null) {
            entity.setNotes(req.getNotes());
        }
    }
}