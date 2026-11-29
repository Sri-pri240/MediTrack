package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.util.Validator;

public class Doctor extends Person {
    private Specialization specialization;
    private double consultationFee;

    public Doctor(String id, String name, int age, String phone, Specialization specialization, double consultationFee)
            throws InvalidDataException {
        super(id, name, age, phone);
        this.specialization = specialization;
        setConsultationFee(consultationFee);
    }

    public Specialization getSpecialization() { return specialization; }
    public void setSpecialization(Specialization specialization) { this.specialization = specialization; }

    public double getConsultationFee() { return consultationFee; }
    public void setConsultationFee(double consultationFee) throws InvalidDataException {
        Validator.validatePositive(consultationFee, "Consultation Fee");
        this.consultationFee = consultationFee;
    }

    @Override
    public boolean matchesKeyword(String keyword) {
        return super.matchesKeyword(keyword) || specialization.name().toLowerCase().contains(keyword.toLowerCase());
    }

    @Override
    public String getDetails() {
        return String.format("Doctor [%s] Dr. %s | %s | Fee: Rs.%.2f | Age: %d",
                id, getName(), specialization, consultationFee, getAge());
    }
}

