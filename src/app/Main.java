package app;

import java.time.LocalDateTime;
import model.Bill;
import model.Doctor;
import model.Patient;
import service.ClinicService;
import service.StandardFeePolicy;
import service.SubsidisedFeePolicy;

public class Main {
    public static void main(String[] args) {
        ClinicService clinic = new ClinicService();

        Doctor doctor = new Doctor("D01", "Dr. Murali", "General Medicine", 500.00);
        LocalDateTime slot1 = LocalDateTime.of(2026, 12, 26, 10, 0);
        LocalDateTime slot2 = LocalDateTime.of(2026, 12, 26, 10, 30);
        doctor.addSlot(slot1);
        doctor.addSlot(slot2);

        Patient walkIn = clinic.registerPatient("P101", "Arun", 25, "walkin");
        Patient senior = clinic.registerPatient("P102", "Meena", 65, "appointment");
        Patient emergency = clinic.registerPatient("P103", "Ravi", 40, "emergency");

        clinic.allocateAppointment(senior, doctor, slot1);
        clinic.allocateTeleAppointment(walkIn, doctor, slot2, "https://clinic.example/meeting/A2");

        System.out.println("REGISTERED PATIENTS");
        for (Patient patient : clinic.getPatients()) {
            System.out.println(patient);
        }

        System.out.println("\nNEXT PATIENT IN QUEUE");
        Patient next = clinic.getNextPatient();
        System.out.println(next.getName() + " - " + next.getCategory());

        Bill standardBill = clinic.generateBill(walkIn, 500.00, new StandardFeePolicy());
        Bill subsidisedBill = clinic.generateBill(senior, 500.00, new SubsidisedFeePolicy(0.20));

        System.out.printf("\nStandard bill: Rs. %.2f%n", standardBill.calculateAmount());
        System.out.printf("Eligible senior bill: Rs. %.2f%n", subsidisedBill.calculateAmount());
        System.out.println("Appointments allocated: " + clinic.getAppointments().size());
        System.out.println("Patients remaining in queue: " + clinic.getWaitingCount());
    }
}
