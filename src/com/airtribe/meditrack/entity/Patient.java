package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.exception.InvalidDataException;
import java.util.ArrayList;
import java.util.List;

public class Patient extends Person implements Cloneable {
    private List<String> medicalHistory;

    public Patient(String id, String name, int age, String phone, List<String> medicalHistory)
            throws InvalidDataException {
        super(id, name, age, phone);
        this.medicalHistory = (medicalHistory != null) ? new ArrayList<>(medicalHistory) : new ArrayList<>();
    }

    public List<String> getMedicalHistory() { return medicalHistory; }
    public void addMedicalRecord(String record) { this.medicalHistory.add(record); }

    @Override
    public Patient clone() {
        try {
            Patient cloned = (Patient) super.clone();
            cloned.medicalHistory = new ArrayList<>(this.medicalHistory);
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError("Cloning failed", e);
        }
    }

    @Override
    public String getDetails() {
        return String.format("Patient [%s] %s | Age: %d | Phone: %s | History: %s",
                id, getName(), getAge(), getPhone(), medicalHistory);
    }
}

