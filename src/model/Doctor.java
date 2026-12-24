package model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Doctor {
    private final String doctorId;
    private final String name;
    private final String specialisation;
    private final double consultationFee;
    private final List<LocalDateTime> availableSlots;

    public Doctor(String doctorId, String name, String specialisation, double consultationFee) {
        if (doctorId == null || doctorId.isBlank()) {
            throw new IllegalArgumentException("Doctor ID cannot be blank");
        }
        if (consultationFee < 0) {
            throw new IllegalArgumentException("Fee cannot be negative");
        }
        this.doctorId = doctorId;
        this.name = name;
        this.specialisation = specialisation;
        this.consultationFee = consultationFee;
        this.availableSlots = new ArrayList<>();
    }

    public String getDoctorId() {
        return doctorId;
    }

    public String getName() {
        return name;
    }

    public String getSpecialisation() {
        return specialisation;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public void addSlot(LocalDateTime slot) {
        if (slot == null || availableSlots.contains(slot)) {
            throw new IllegalArgumentException("Slot is invalid or already added");
        }
        availableSlots.add(slot);
    }

    public boolean hasSlot(LocalDateTime slot) {
        return availableSlots.contains(slot);
    }

    public void removeSlot(LocalDateTime slot) {
        availableSlots.remove(slot);
    }

    public List<LocalDateTime> getAvailableSlots() {
        return new ArrayList<>(availableSlots);
    }
}
