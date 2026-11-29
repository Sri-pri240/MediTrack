package com.airtribe.meditrack;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.entity.*;
import com.airtribe.meditrack.service.*;
import com.airtribe.meditrack.util.AIHelper;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Trigger static block in Constants
        System.out.println("Welcome to MediTrack Clinic Management System (Tax: " + (Constants.TAX_RATE * 100) + "%)");

        DoctorService doctorService = new DoctorService();
        PatientService patientService = new PatientService();
        AppointmentService appointmentService = new AppointmentService();

        // Check for --loadData command-line argument
        for (String arg : args) {
            if ("--loadData".equalsIgnoreCase(arg)) {
                System.out.println("[CLI] --loadData detected. Loading persisted CSV records...");
                doctorService.loadFromCSV();
                patientService.loadFromCSV();
            }
        }

        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n========= MEDITRACK MENU =========");
            System.out.println("1. Add Doctor");
            System.out.println("2. View All Doctors");
            System.out.println("3. Add Patient");
            System.out.println("4. Search Patient (by ID / Name / Age)");
            System.out.println("5. Book Appointment");
            System.out.println("6. View Appointments & Generate Bill");
            System.out.println("7. Cancel Appointment");
            System.out.println("8. AI Doctor & Slot Recommendation");
            System.out.println("9. Analytics (Streams: Avg Fee & Appointments/Doctor)");
            System.out.println("10. Save Data to CSV & Exit");
            System.out.print("Choose an option: ");

            String choice = sc.nextLine();
            try {
                switch (choice) {
                    case "1":
                        System.out.print("Doctor Name: ");
                        String dName = sc.nextLine();
                        System.out.print("Age: ");
                        int dAge = Integer.parseInt(sc.nextLine());
                        System.out.print("Phone: ");
                        String dPhone = sc.nextLine();
                        System.out.print("Specialization (CARDIOLOGY, DERMATOLOGY, GENERAL_MEDICINE, NEUROLOGY, ORTHOPEDICS, PEDIATRICS): ");
                        Specialization spec = Specialization.valueOf(sc.nextLine().trim().toUpperCase());
                        System.out.print("Consultation Fee: ");
                        double fee = Double.parseDouble(sc.nextLine());
                        Doctor doc = doctorService.addDoctor(dName, dAge, dPhone, spec, fee);
                        System.out.println("Added: " + doc.getDetails());
                        break;

                    case "2":
                        doctorService.getAllDoctors().forEach(d -> System.out.println(d.getDetails()));
                        break;

                    case "3":
                        System.out.print("Patient Name: ");
                        String pName = sc.nextLine();
                        System.out.print("Age: ");
                        int pAge = Integer.parseInt(sc.nextLine());
                        System.out.print("Phone: ");
                        String pPhone = sc.nextLine();
                        System.out.print("Medical History (comma separated or blank): ");
                        String hist = sc.nextLine();
                        List<String> histList = hist.isEmpty() ? new ArrayList<>() : List.of(hist.split(","));
                        Patient pat = patientService.addPatient(pName, pAge, pPhone, histList);
                        System.out.println("Added: " + pat.getDetails());
                        break;

                    case "4":
                        System.out.print("Search by (1) ID, (2) Name, (3) Age: ");
                        String sType = sc.nextLine();
                        if ("1".equals(sType)) {
                            System.out.print("Enter ID: ");
                            Patient found = patientService.searchPatient(sc.nextLine());
                            System.out.println(found != null ? found.getDetails() : "Not found.");
                        } else if ("2".equals(sType)) {
                            System.out.print("Enter Name: ");
                            patientService.searchPatientByName(sc.nextLine()).forEach(p -> System.out.println(p.getDetails()));
                        } else if ("3".equals(sType)) {
                            System.out.print("Enter Age: ");
                            patientService.searchPatient(Integer.parseInt(sc.nextLine())).forEach(p -> System.out.println(p.getDetails()));
                        }
                        break;

                    case "5":
                        System.out.print("Enter Doctor ID: ");
                        Doctor d = doctorService.getDoctorById(sc.nextLine());
                        System.out.print("Enter Patient ID: ");
                        Patient p = patientService.searchPatient(sc.nextLine());
                        if (d != null && p != null) {
                            Appointment apt = appointmentService.bookAppointment(d, p, LocalDateTime.now().plusDays(1));
                            System.out.println("Booked: " + apt.getDetails());
                        } else {
                            System.out.println("Invalid Doctor or Patient ID.");
                        }
                        break;

                    case "6":
                        appointmentService.getAllAppointments().forEach(a -> System.out.println(a.getDetails()));
                        System.out.print("Enter Appointment ID to generate bill (or press Enter to skip): ");
                        String aptId = sc.nextLine();
                        if (!aptId.isEmpty()) {
                            System.out.print("Bill Type (STANDARD / INSURANCE): ");
                            Bill bill = appointmentService.generateBill(aptId, sc.nextLine());
                            bill.printReceiptHeader();
                            System.out.println(bill.getDetails());
                        }
                        break;

                    case "7":
                        System.out.print("Enter Appointment ID to cancel: ");
                        appointmentService.cancelAppointment(sc.nextLine());
                        System.out.println("Appointment cancelled.");
                        break;

                    case "8":
                        System.out.print("Enter your symptoms: ");
                        Specialization rec = AIHelper.recommendSpecialization(sc.nextLine());
                        System.out.println("Recommended Specialization: " + rec);
                        System.out.println("Available Doctors:");
                        doctorService.filterBySpecialization(rec).forEach(docItem -> System.out.println(" - " + docItem.getDetails()));
                        System.out.println("Suggested Slots: " + AIHelper.suggestSlots());
                        break;

                    case "9":
                        System.out.printf("Average Doctor Consultation Fee: Rs.%.2f%n", doctorService.getAverageConsultationFee());
                        System.out.println("Appointments per Doctor: " + appointmentService.getAppointmentsCountPerDoctor());
                        break;

                    case "10":
                        doctorService.saveToCSV();
                        patientService.saveToCSV();
                        System.out.println("Data saved to CSV. Exiting...");
                        running = false;
                        break;

                    default:
                        System.out.println("Invalid option.");
                }
            } catch (Exception e) {
                System.err.println("[ERROR] " + e.getMessage());
            }
        }
        sc.close();
    }
}

