package model;

public abstract class Patient implements QueueEligible, Notifiable {
    private final String patientId;
    private String name;
    private int age;
    private int tokenNumber;

    public Patient(String patientId, String name, int age) {
        this(patientId, name, age, 0);
    }

    public Patient(String patientId, String name, int age, int tokenNumber) {
        if (patientId == null || patientId.isBlank()) {
            throw new IllegalArgumentException("Patient ID cannot be blank");
        }
        this.patientId = patientId;
        setName(name);
        setAge(age);
        setTokenNumber(tokenNumber);
    }

    public String getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank");
        }
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 0 || age > 120) {
            throw new IllegalArgumentException("Age must be between 0 and 120");
        }
        this.age = age;
    }

    public int getTokenNumber() {
        return tokenNumber;
    }

    public void setTokenNumber(int tokenNumber) {
        if (tokenNumber < 0) {
            throw new IllegalArgumentException("Token cannot be negative");
        }
        this.tokenNumber = tokenNumber;
    }

    public abstract String getCategory();

    @Override
    public void sendNotification(String message) {
        System.out.println("Notification to " + name + ": " + message);
    }

    @Override
    public int calculatePriority() {
        return age >= 60 ? 2 : 1;
    }

    @Override
    public String toString() {
        return patientId + " - " + name + " (" + getCategory() + "), token " + tokenNumber;
    }
}
