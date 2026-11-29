package com.airtribe.meditrack.service;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.util.CSVUtil;
import com.airtribe.meditrack.util.DataStore;
import com.airtribe.meditrack.util.IdGenerator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class PatientService {
    private final DataStore<Patient> patientStore = new DataStore<>();

    public Patient addPatient(String name, int age, String phone, List<String> history) throws InvalidDataException {
        String id = IdGenerator.getInstance().nextId("PAT");
        Patient p = new Patient(id, name, age, phone, history);
        patientStore.add(id, p);
        return p;
    }

    public List<Patient> getAllPatients() {
        return patientStore.getAll();
    }

    public Patient searchPatient(String id) {
        return patientStore.getById(id);
    }

    public List<Patient> searchPatientByName(String name) {
        return patientStore.getAll().stream()
                .filter(p -> p.getName().toLowerCase().contains(name.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<Patient> searchPatient(int age) {
        return patientStore.getAll().stream()
                .filter(p -> p.getAge() == age)
                .collect(Collectors.toList());
    }

    public void saveToCSV() {
        List<String> lines = new ArrayList<>();
        for (Patient p : patientStore.getAll()) {
            String historyStr = String.join(";", p.getMedicalHistory());
            lines.add(String.join(",", p.getId(), p.getName(), String.valueOf(p.getAge()), p.getPhone(), historyStr));
        }
        CSVUtil.writeLines(Constants.PATIENTS_CSV, lines);
    }

    public void loadFromCSV() {
        for (String[] row : CSVUtil.readCSV(Constants.PATIENTS_CSV)) {
            try {
                if (row.length >= 4) {
                	if (row.length >= 4) {
                	    List<String> history = (row.length > 4 && !row[4].isEmpty())
                	            ? Arrays.asList(row[4].split(";")) : new ArrayList<>();
                	    Patient p = new Patient(row[0], row[1], Integer.parseInt(row[2]), row[3], history);
                	    patientStore.add(p.getId(), p);
                	}
   
                    
                }
            } catch (Exception e) {
                System.err.println("[WARN] Skipped invalid patient CSV row: " + e.getMessage());
            }
        }
    }
}

