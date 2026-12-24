package service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import model.Appointment;
import model.AppointmentPatient;
import model.Bill;
import model.Doctor;
import model.EmergencyPatient;
import model.Patient;
import model.TeleConsultationAppointment;
import model.WalkInPatient;

public class ClinicService {
    private final List<Patient> patients = new ArrayList<>();
    private final List<Appointment> appointments = new ArrayList<>();
    private final List<Patient> waitingQueue = new ArrayList<>();
    private final Set<String> patientIds = new HashSet<>();
    private int nextAppointmentId = 1;
    private int nextBillId = 1;

    public Patient registerPatient(String id, String name, int age, String category) {
        if (patientIds.contains(id)) {
            throw new IllegalArgumentException("Patient ID already exists");
        }

        Patient patient;
        switch (category.toLowerCase()) {
            case "walkin":
                patient = new WalkInPatient(id, name, age);
                break;
            case "appointment":
                patient = new AppointmentPatient(id, name, age);
                break;
            case "emergency":
                patient = new EmergencyPatient(id, name, age);
                break;
            default:
                throw new IllegalArgumentException("Unknown patient category");
        }

        patient.setTokenNumber(TokenGenerator.generateToken());
        patients.add(patient);
        patientIds.add(id);
        waitingQueue.add(patient);
        return patient;
    }

    public Appointment allocateAppointment(Patient patient, Doctor doctor, LocalDateTime slot) {
        if (patient == null || doctor == null || slot == null) {
            throw new IllegalArgumentException("Appointment details are required");
        }
        if (!doctor.hasSlot(slot)) {
            throw new IllegalStateException("No available slot for this doctor");
        }
        for (Appointment appointment : appointments) {
            if (appointment.getDoctor().getDoctorId().equals(doctor.getDoctorId())
                    && appointment.getDateTime().equals(slot)) {
                throw new IllegalStateException("Doctor already has an appointment at this time");
            }
        }

        Appointment appointment = new Appointment(
                "A" + nextAppointmentId++, patient, doctor, slot);
        appointments.add(appointment);
        doctor.removeSlot(slot);
        return appointment;
    }

    public TeleConsultationAppointment allocateTeleAppointment(
            Patient patient, Doctor doctor, LocalDateTime slot, String meetingLink) {
        if (!doctor.hasSlot(slot)) {
            throw new IllegalStateException("No available slot for this doctor");
        }
        for (Appointment appointment : appointments) {
            if (appointment.getDoctor().getDoctorId().equals(doctor.getDoctorId())
                    && appointment.getDateTime().equals(slot)) {
                throw new IllegalStateException("Doctor already has an appointment at this time");
            }
        }
        TeleConsultationAppointment appointment = new TeleConsultationAppointment(
                "A" + nextAppointmentId++, patient, doctor, slot, meetingLink);
        appointments.add(appointment);
        doctor.removeSlot(slot);
        return appointment;
    }

    public Patient getNextPatient() {
        if (waitingQueue.isEmpty()) {
            return null;
        }
        waitingQueue.sort(Comparator.comparingInt(Patient::calculatePriority).reversed()
                .thenComparingInt(Patient::getTokenNumber));
        return waitingQueue.remove(0);
    }

    public Bill generateBill(Patient patient, double fee, FeePolicy policy) {
        return new Bill("B" + nextBillId++, patient, fee, policy);
    }

    public List<Patient> getPatients() {
        return new ArrayList<>(patients);
    }

    public List<Appointment> getAppointments() {
        return new ArrayList<>(appointments);
    }

    public int getWaitingCount() {
        return waitingQueue.size();
    }
}
