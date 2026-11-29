package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.constants.Constants;
import com.airtribe.meditrack.interfaces.Payable;

public class Bill extends MedicalEntity implements Payable {
    private Appointment appointment;
    private double discountRate;

    public Bill(String id, Appointment appointment, double discountRate) {
        super(id);
        this.appointment = appointment;
        this.discountRate = discountRate;
    }

    @Override
    public double calculateTotal() {
        double base = appointment.getDoctor().getConsultationFee();
        double discounted = base * (1 - discountRate);
        return discounted + (discounted * Constants.TAX_RATE);
    }

    public BillSummary generateSummary() {
        double base = appointment.getDoctor().getConsultationFee() * (1 - discountRate);
        double tax = base * Constants.TAX_RATE;
        double total = base + tax;
        return new BillSummary(id, appointment.getPatient().getName(),
                appointment.getDoctor().getName(), base, tax, total);
    }

    @Override
    public String getDetails() {
        return generateSummary().toString();
    }
}

