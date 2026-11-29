package com.airtribe.meditrack.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

public final class BillSummary implements Serializable {
    private static final long serialVersionUID = 1L;
    private final String billId;
    private final String patientName;
    private final String doctorName;
    private final double baseAmount;
    private final double taxAmount;
    private final double totalAmount;
    private final LocalDateTime generatedAt;

    public BillSummary(String billId, String patientName, String doctorName,
                       double baseAmount, double taxAmount, double totalAmount) {
        this.billId = billId;
        this.patientName = patientName;
        this.doctorName = doctorName;
        this.baseAmount = baseAmount;
        this.taxAmount = taxAmount;
        this.totalAmount = totalAmount;
        this.generatedAt = LocalDateTime.now();
    }

    public String getBillId() { return billId; }
    public String getPatientName() { return patientName; }
    public String getDoctorName() { return doctorName; }
    public double getBaseAmount() { return baseAmount; }
    public double getTaxAmount() { return taxAmount; }
    public double getTotalAmount() { return totalAmount; }
    public LocalDateTime getGeneratedAt() { return generatedAt; }

    @Override
    public String toString() {
        return String.format("BillSummary [%s] Patient: %s | Doctor: Dr. %s | Base: Rs.%.2f | Tax: Rs.%.2f | Total: Rs.%.2f | Time: %s",
                billId, patientName, doctorName, baseAmount, taxAmount, totalAmount, generatedAt);
    }
}
