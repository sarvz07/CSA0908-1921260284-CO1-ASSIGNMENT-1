package service;

import model.Patient;

public interface FeePolicy {
    double apply(double baseFee, Patient patient);
}
