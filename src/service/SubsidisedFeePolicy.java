package service;

import model.Patient;

public class SubsidisedFeePolicy implements FeePolicy {
    private final double discountRate;

    public SubsidisedFeePolicy(double discountRate) {
        if (discountRate < 0 || discountRate > 1) {
            throw new IllegalArgumentException("Discount rate must be from 0 to 1");
        }
        this.discountRate = discountRate;
    }

    @Override
    public double apply(double baseFee, Patient patient) {
        boolean eligible = patient.getAge() >= 60;
        return eligible ? baseFee * (1 - discountRate) : baseFee;
    }
}
