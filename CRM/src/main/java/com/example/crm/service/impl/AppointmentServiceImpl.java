package com.example.crm.service.impl;

import com.example.crm.entity.*;
import com.example.crm.entity.dtos.appointment.AppointmentDto;
import com.example.crm.mappers.AppointmentMapper;
import com.example.crm.repository.*;
import com.example.crm.service.AppointmentService;
import com.example.crm.service.NotificationService;
import com.example.crm.service.WhatsAppService;
import com.example.crm.util.enums.NotificationType;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class AppointmentServiceImpl implements AppointmentService {

    private final WhatsAppService whatsAppService;
    private final NotificationService notificationService;

    private final AppointmentRepository appointmentRepository;
    private final CustomerRepository customerRepository;
    private final EmployeeRepository employeeRepository;
    private final SpaServiceRepository spaServiceRepository;
    private final ServiceVariantRepository variantRepository;
    private final ServicePackageRepository packageRepository;
    private final AppointmentMapper appointmentMapper;

    // ─────────────────────────────────────────────────────────────
    // CREATE
    // ─────────────────────────────────────────────────────────────

    @Override
    public AppointmentDto.Response createAppointment(AppointmentDto.CreateRequest request) {

        Appointment appointment = appointmentMapper.toEntity(request);

        // 1. Customer (required)
        Customer customer = customerRepository.findById(request.getCustomerId())
                .orElseThrow(() ->
                        new EntityNotFoundException("Customer not found: " + request.getCustomerId())
                );
        appointment.setCustomer(customer);

        // 2. Spa Service (required)
        if (request.getSpaServiceId() != null) {
            appointment.setSpaService(spaServiceRepository.findById(request.getSpaServiceId())
                    .orElseThrow(() ->
                            new EntityNotFoundException("SpaService not found: " + request.getSpaServiceId())
                    ));
        }

        // 3. Service Variant (optional)
        if (request.getServiceVariantId() != null) {
            appointment.setServiceVariant(variantRepository.findById(request.getServiceVariantId())
                    .orElseThrow(() ->
                            new EntityNotFoundException("ServiceVariant not found: " + request.getServiceVariantId())
                    ));
        }

        // 4. Service Package (optional)
        if (request.getServicePackageId() != null) {
            appointment.setServicePackage(packageRepository.findById(request.getServicePackageId())
                    .orElseThrow(() ->
                            new EntityNotFoundException("ServicePackage not found: " + request.getServicePackageId())
                    ));
        }

        // 5. ✅ Employee (optional — admin assigns during creation)
        Employee employee = null;
        if (request.getEmployeeId() != null) {

            employee = employeeRepository.findById(request.getEmployeeId())
                    .orElseThrow(() ->
                            new EntityNotFoundException("Employee not found: " + request.getEmployeeId())
                    );

            // ✅ Check availability flag
            if (!employee.getIsAvailable()) {
                throw new IllegalStateException(
                        "Employee '" + employee.getName() + "' is currently not available."
                );
            }

            // ✅ Check double booking — same employee, same date, same time
            boolean alreadyBooked = appointmentRepository
                    .existsByEmployeeIdAndAppointmentDateAndAppointmentTime(
                            employee.getId(),
                            request.getAppointmentDate(),
                            request.getAppointmentTime()
                    );

            if (alreadyBooked) {
                throw new IllegalStateException(
                        "Employee '" + employee.getName() + "' is already booked on " +
                                request.getAppointmentDate() + " at " + request.getAppointmentTime()
                );
            }

            appointment.setEmployee(employee);
        }

        // 6. Save
        Appointment saved = appointmentRepository.saveAndFlush(appointment);

        // 7. ✅ WhatsApp to Customer
        try {
            String customerMobile = WhatsAppService.formatIndianMobile(customer.getMobile());
            String serviceName = saved.getSpaService() != null
                    ? saved.getSpaService().getName()
                    : "Spa Service";

            whatsAppService.sendAppointmentConfirmation(
                    customerMobile,
                    customer.getName(),
                    serviceName,
                    saved.getAppointmentDate(),
                    saved.getAppointmentTime(),
                    employee != null ? employee.getName() : null
            );

            log.info("WhatsApp confirmation sent to customer: {}", customer.getMobile());

        } catch (Exception e) {
            log.warn("WhatsApp to customer failed: {}", e.getMessage());
        }

        // 8. ✅ WhatsApp to Employee (only if assigned)
        if (employee != null) {
            try {
                String employeeMobile = WhatsAppService.formatIndianMobile(employee.getMobile());
                String serviceName = saved.getSpaService() != null
                        ? saved.getSpaService().getName()
                        : "Spa Service";

                whatsAppService.sendEmployeeAssignmentNotification(
                        employeeMobile,
                        employee.getName(),
                        customer.getName(),
                        serviceName,
                        saved.getAppointmentDate(),
                        saved.getAppointmentTime()
                );

                log.info("WhatsApp assignment sent to employee: {}", employee.getMobile());

            } catch (Exception e) {
                log.warn("WhatsApp to employee failed: {}", e.getMessage());
            }

            // 9. ✅ Notification for Employee
            notificationService.saveNotification(
                    employee.getId().toString(),
                    "New appointment assigned: " + customer.getName() +
                            " on " + saved.getAppointmentDate() +
                            " at " + saved.getAppointmentTime(),
                    NotificationType.EMPLOYEE_ASSIGNED,
                    saved.getId()
            );
        }

        // 10. ✅ Notification for Customer
        notificationService.saveNotification(
                customer.getId().toString(),
                "Your appointment on " + saved.getAppointmentDate() +
                        " at " + saved.getAppointmentTime() + " is confirmed." +
                        (employee != null ? " Therapist: " + employee.getName() : ""),
                NotificationType.APPOINTMENT_CREATED,
                saved.getId()
        );

        return appointmentMapper.toResponse(saved);
    }

    // ─────────────────────────────────────────────────────────────
    // ASSIGN EMPLOYEE (after creation)
    // ─────────────────────────────────────────────────────────────

    @Override
    public AppointmentDto.Response assignEmployee(AppointmentDto.AssignEmployeeRequest request) {

        Appointment appointment = findById(request.getAppointmentId());

        Employee employee = employeeRepository.findById(request.getEmployeeId())
                .orElseThrow(() ->
                        new EntityNotFoundException("Employee not found: " + request.getEmployeeId())
                );

        // ✅ Check availability
        if (!employee.getIsAvailable()) {
            throw new IllegalStateException("Employee '" + employee.getName() + "' is not available.");
        }

        // ✅ Check double booking
        boolean alreadyBooked = appointmentRepository
                .existsByEmployeeIdAndAppointmentDateAndAppointmentTime(
                        employee.getId(),
                        appointment.getAppointmentDate(),
                        appointment.getAppointmentTime()
                );

        if (alreadyBooked) {
            throw new IllegalStateException(
                    "Employee '" + employee.getName() + "' is already booked at this time."
            );
        }

        appointment.setEmployee(employee);
        employee.setIsAvailable(false);

        Appointment saved = appointmentRepository.save(appointment);

        // ✅ WhatsApp to Employee
        try {
            whatsAppService.sendEmployeeAssignmentNotification(
                    WhatsAppService.formatIndianMobile(employee.getMobile()),
                    employee.getName(),
                    saved.getCustomer().getName(),
                    saved.getSpaService() != null ? saved.getSpaService().getName() : "Spa",
                    saved.getAppointmentDate(),
                    saved.getAppointmentTime()
            );
        } catch (Exception e) {
            log.warn("Employee WhatsApp notification failed: {}", e.getMessage());
        }

        // ✅ Notification for Employee
        notificationService.saveNotification(
                employee.getId().toString(),
                "New appointment assigned: " + saved.getCustomer().getName() +
                        " on " + saved.getAppointmentDate(),
                NotificationType.EMPLOYEE_ASSIGNED,
                saved.getId()
        );

        return appointmentMapper.toResponse(saved);
    }

    // ─────────────────────────────────────────────────────────────
    // UPDATE
    // ─────────────────────────────────────────────────────────────

    @Override
    public AppointmentDto.Response updateAppointment(AppointmentDto.UpdateRequest request) {
        Appointment appointment = findById(request.getId());
        appointmentMapper.updateEntity(request, appointment);
        return appointmentMapper.toResponse(appointmentRepository.save(appointment));
    }

    // ─────────────────────────────────────────────────────────────
    // READ
    // ─────────────────────────────────────────────────────────────

    @Override
    @Transactional(readOnly = true)
    public AppointmentDto.Response getAppointmentById(UUID id) {
        return appointmentMapper.toResponse(findById(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<AppointmentDto.Response> getAllAppointments() {
        return appointmentRepository.findAll()
                .stream()
                .map(appointmentMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<AppointmentDto.Response> getAppointmentsByDate(LocalDate date) {
        return appointmentRepository.findByAppointmentDate(date)
                .stream()
                .map(appointmentMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<AppointmentDto.Response> getAppointmentsByEmployee(UUID employeeId) {
        return appointmentRepository.findByEmployeeId(employeeId)
                .stream()
                .map(appointmentMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public long getDailyAppointmentCount() {
        return appointmentRepository.countByAppointmentDate(LocalDate.now());
    }

    @Override
    @Transactional(readOnly = true)
    public List<AppointmentDto.Response> searchAppointments(AppointmentDto.SearchRequest request) {
        return appointmentRepository
                .searchByFilters(request.getDate(), request.getEmployeeId(), request.getStatus())
                .stream()
                .map(appointmentMapper::toResponse)
                .toList();
    }

    // ─────────────────────────────────────────────────────────────
    // DELETE
    // ─────────────────────────────────────────────────────────────

    @Override
    public void deleteAppointment(UUID id) {
        Appointment appointment = findById(id);
        appointmentRepository.deleteById(appointment.getId());
    }

    // ─────────────────────────────────────────────────────────────
    // PRIVATE HELPER
    // ─────────────────────────────────────────────────────────────

    private Appointment findById(UUID id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException("Appointment not found: " + id)
                );
    }
}