package service;

import model.Patient;

public class StandardFeePolicy implements FeePolicy {
    @Override
    public double apply(double baseFee, Patient patient) {
        return baseFee;
    }
}
