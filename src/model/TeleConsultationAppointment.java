package model;

import java.time.LocalDateTime;

public class TeleConsultationAppointment extends Appointment {
    private final String meetingLink;

    public TeleConsultationAppointment(String id, Patient patient, Doctor doctor,
                                       LocalDateTime dateTime, String meetingLink) {
        super(id, patient, doctor, dateTime);
        if (meetingLink == null || meetingLink.isBlank()) {
            throw new IllegalArgumentException("Meeting link cannot be blank");
        }
        this.meetingLink = meetingLink;
    }

    public String getMeetingLink() {
        return meetingLink;
    }

    @Override
    public boolean isTeleConsultation() {
        return true;
    }
}
