# Q4 – Design Classes, Objects and Constructors (4 marks)

## Class design

| Class | Important fields | Methods |
|---|---|---|
| Patient | patientId, name, age, tokenNumber | getters, validated setters, calculatePriority |
| Doctor | doctorId, name, specialisation, consultationFee, availableSlots | addSlot, hasSlot, removeSlot |
| Appointment | appointmentId, patient, doctor, dateTime | getters, isTeleConsultation |
| Bill | billId, patient, consultationFee, feePolicy | calculateAmount |

## Relationships
- One Patient can have multiple Appointments over time.
- One Doctor can have multiple Appointments at different times.
- Each Appointment refers to one Patient and one Doctor.
- A Bill refers to one Patient and a fee policy.

## Constructor overloading, this and super
`Patient` has two constructors: one accepts patient details and another also accepts a token number. `this(...)` calls the second constructor from the first. The specialised patient constructors call `super(id, name, age)` to initialise the common patient state.

Example:

```java
Patient p = new WalkInPatient("P101", "Arun", 25);
Doctor d = new Doctor("D01", "Dr. Murali", "General Medicine", 500.0);
```

## Preventing invalid object states
Constructors reject blank IDs, null appointment references and negative fees. Patient setters reject blank names and invalid ages. Fields are private and are changed only through validated methods. This prevents an object from being created with incomplete or invalid core data.
