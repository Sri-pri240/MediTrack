package com.airtribe.meditrack.service;

import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.exception.AppointmentNotFoundException;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.util.IdGenerator;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AppointmentService {
    private final DataStore<Appointment> appointmentStore = new DataStore<>();

    public Appointment bookAppointment(Doctor doctor, Patient patient, LocalDateTime dateTime) {
        String id = IdGenerator.getInstance().nextId("APT");
        Appointment apt = new Appointment(id, doctor, patient, dateTime);
        appointmentStore.add(id, apt);
        System.out.println("[NOTIFICATION] Reminder scheduled for " + patient.getName() + " with Dr. " + doctor.getName());
        return apt;
    }

    public void cancelAppointment(String appointmentId) throws AppointmentNotFoundException {
        Appointment apt = appointmentStore.getById(appointmentId);
        if (apt == null) {
            throw new AppointmentNotFoundException("Appointment ID not found: " + appointmentId);
        }
        apt.setStatus(AppointmentStatus.CANCELLED);
    }

    public List<Appointment> getAllAppointments() {
        return appointmentStore.getAll();
    }

    public Bill generateBill(String appointmentId, String billType) throws AppointmentNotFoundException {
        Appointment apt = appointmentStore.getById(appointmentId);
        if (apt == null) {
            throw new AppointmentNotFoundException("Cannot bill missing appointment: " + appointmentId);
        }
        double discount = "INSURANCE".equalsIgnoreCase(billType) ? 0.20 : 0.0;
        String billId = IdGenerator.getInstance().nextId("BILL");
        return new Bill(billId, apt, discount);
    }

    public Map<String, Long> getAppointmentsCountPerDoctor() {
        return appointmentStore.getAll().stream()
                .collect(Collectors.groupingBy(a -> a.getDoctor().getName(), Collectors.counting()));
    }
}

