package com.example.crm.scheduler;



import com.example.crm.entity.Appointment;
import com.example.crm.util.enums.NotificationType;
import com.example.crm.repository.AppointmentRepository;
import com.example.crm.service.NotificationService;
import com.example.crm.service.WhatsAppService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class AppointmentReminderScheduler {

    private final AppointmentRepository appointmentRepository;
    private final WhatsAppService whatsAppService;
    private final NotificationService notificationService;

    // Runs every hour
    @Scheduled(cron = "0 0 * * * *")
    public void sendHourlyReminders() {

        LocalDate today = LocalDate.now();
        LocalTime start = LocalTime.now().plusMinutes(55);
        LocalTime end = LocalTime.now().plusMinutes(65);

        List<Appointment> list = appointmentRepository.findByAppointmentDate(today)
                .stream()
                .filter(a -> a.getAppointmentTime() != null
                        && a.getAppointmentTime().isAfter(start)
                        && a.getAppointmentTime().isBefore(end))
                .toList();

        log.info("Found {} appointments for reminder", list.size());

        list.forEach(this::sendReminder);
    }

    private void sendReminder(Appointment appt) {
        try {
            String mobile = WhatsAppService.formatIndianMobile(appt.getCustomer().getMobile());

            String service = appt.getSpaService() != null
                    ? appt.getSpaService().getName()
                    : "Spa Service";

            whatsAppService.sendAppointmentReminder(
                    mobile,
                    appt.getCustomer().getName(),
                    service,
                    appt.getAppointmentDate(),
                    appt.getAppointmentTime()
            );

            notificationService.saveNotification(
                    appt.getCustomer().getId().toString(),
                    "Reminder: Your appointment is at " + appt.getAppointmentTime(),
                    NotificationType.APPOINTMENT_REMINDER,
                    appt.getId()
            );

        } catch (Exception e) {
            log.error("Reminder failed: {}", e.getMessage());
        }
    }
}