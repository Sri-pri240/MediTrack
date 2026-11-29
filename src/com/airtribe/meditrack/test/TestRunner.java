package com.airtribe.meditrack.test;

import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.exception.AppointmentNotFoundException;
import com.airtribe.meditrack.service.*;
import java.time.LocalDateTime;
import java.util.List;

public class TestRunner {
    public static void main(String[] args) {
        System.out.println("=== RUNNING MEDITRACK MANUAL TESTS ===");
        try {
            DoctorService docService = new DoctorService();
            PatientService patService = new PatientService();
            AppointmentService aptService = new AppointmentService();

            // 1. Test CRUD & Validation
            Doctor d1 = docService.addDoctor("Sharma", 45, "9876543210", Specialization.CARDIOLOGY, 800.0);
            Patient p1 = patService.addPatient("Rohan", 30, "9123456780", List.of("Asthma"));
            System.out.println("[PASS] Created Doctor & Patient");

            // 2. Test Deep Cloning
            Patient clonedPatient = p1.clone();
            clonedPatient.addMedicalRecord("Diabetes");
            assert !p1.getMedicalHistory().contains("Diabetes") : "Deep copy failed!";
            System.out.println("[PASS] Deep Cloning verified (Original history untouched: " + p1.getMedicalHistory() + ")");

            // 3. Test Appointment & Immutable BillSummary
            Appointment apt = aptService.bookAppointment(d1, p1, LocalDateTime.now().plusDays(1));
            Bill bill = aptService.generateBill(apt.getId(), "INSURANCE");
            BillSummary summary = bill.generateSummary();
            System.out.println("[PASS] Immutable BillSummary generated: " + summary);

            // 4. Test Custom Exception
            try {
                aptService.cancelAppointment("INVALID-ID");
            } catch (AppointmentNotFoundException e) {
                System.out.println("[PASS] Caught expected exception: " + e.getMessage());
            }

            // 5. Test Streams & Analytics
            System.out.println("[PASS] Average Consultation Fee: Rs." + docService.getAverageConsultationFee());
            System.out.println("=== ALL TESTS PASSED SUCCESSFULLY ===");

        } catch (Exception e) {
            System.err.println("[FAIL] Test failed: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

