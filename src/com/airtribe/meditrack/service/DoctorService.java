package com.airtribe.meditrack.service;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Specialization;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.util.CSVUtil;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.util.IdGenerator;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class DoctorService {
    private final DataStore<Doctor> doctorStore = new DataStore<>();

    public Doctor addDoctor(String name, int age, String phone, Specialization spec, double fee)
            throws InvalidDataException {
        String id = IdGenerator.getInstance().nextId("DOC");
        Doctor doc = new Doctor(id, name, age, phone, spec, fee);
        doctorStore.add(id, doc);
        return doc;
    }

    public Doctor getDoctorById(String id) {
        return doctorStore.getById(id);
    }

    public List<Doctor> getAllDoctors() {
        return doctorStore.getAll();
    }

    public List<Doctor> filterBySpecialization(Specialization spec) {
        return doctorStore.getAll().stream()
                .filter(d -> d.getSpecialization() == spec)
                .collect(Collectors.toList());
    }

    public double getAverageConsultationFee() {
        return doctorStore.getAll().stream()
                .mapToDouble(Doctor::getConsultationFee)
                .average()
                .orElse(0.0);
    }

    public void saveToCSV() {
        List<String> lines = new ArrayList<>();
        for (Doctor d : doctorStore.getAll()) {
            lines.add(String.join(",", d.getId(), d.getName(), String.valueOf(d.getAge()),
                    d.getPhone(), d.getSpecialization().name(), String.valueOf(d.getConsultationFee())));
        }
        CSVUtil.writeLines(Constants.DOCTORS_CSV, lines);
    }

    public void loadFromCSV() {
        for (String[] row : CSVUtil.readCSV(Constants.DOCTORS_CSV)) {
            try {
                if (row.length >= 6) {
                	Doctor d = new Doctor(row[0], row[1], Integer.parseInt(row[2]),
                	        row[3], Specialization.valueOf(row[4]), Double.parseDouble(row[5]));
   
                    
                }
            } catch (Exception e) {
                System.err.println("[WARN] Skipped invalid doctor CSV row: " + e.getMessage());
            }
        }
    }
}
