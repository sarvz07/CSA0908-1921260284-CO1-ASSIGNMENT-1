package model;

import service.FeePolicy;

public class Bill implements Payable {
    private final String billId;
    private final Patient patient;
    private final double consultationFee;
    private final FeePolicy feePolicy;

    public Bill(String billId, Patient patient, double consultationFee, FeePolicy feePolicy) {
        if (billId == null || billId.isBlank() || patient == null || feePolicy == null) {
            throw new IllegalArgumentException("Bill details are required");
        }
        if (consultationFee < 0) {
            throw new IllegalArgumentException("Fee cannot be negative");
        }
        this.billId = billId;
        this.patient = patient;
        this.consultationFee = consultationFee;
        this.feePolicy = feePolicy;
    }

    public String getBillId() {
        return billId;
    }

    public Patient getPatient() {
        return patient;
    }

    @Override
    public double calculateAmount() {
        return feePolicy.apply(consultationFee, patient);
    }
}
