# Q1 – Analyse the Problem and Identify Objects (4 marks)

## Inputs
- Patient ID, name, age and category (walk-in, appointment or emergency).
- Doctor ID, name, specialisation and consultation fee.
- Appointment date and time.
- Emergency status, senior-citizen age eligibility and payment information.

## Outputs
- Registered patient details and token number.
- Doctor schedule and appointment confirmation.
- Next patient selected from the queue.
- Consultation bill and daily summary.

## Candidate classes and responsibilities

| Class | Entity / purpose | Main attributes | Main operations |
|---|---|---|---|
| Patient | Common patient entity | patientId, name, age, tokenNumber | validation, category, priority |
| WalkInPatient | Walk-in patient type | inherited patient data | category identification |
| AppointmentPatient | Booked patient type | inherited patient data | category identification |
| EmergencyPatient | Emergency patient type | inherited patient data | highest queue priority |
| Doctor | Doctor entity | doctorId, name, specialisation, consultationFee, availableSlots | add/check/remove slot |
| Appointment | Booking entity | appointmentId, patient, doctor, dateTime | appointment details |
| Bill | Payment record | billId, patient, consultationFee, feePolicy | calculateAmount |
| ClinicService | Coordinates the system | patient, appointment and queue collections | register, allocate, select, bill |

An entity is an object with its own identity, such as Patient or Doctor. Attributes describe an entity, such as age or specialisation. Operations are actions, such as registerPatient() or allocateAppointment().

## Business rules and assumptions
1. Every patient ID must be non-empty and unique within the centre.
2. Each registered patient receives a token number. The demonstration uses a single centre-wide increasing sequence.
3. A doctor cannot have two appointments at the same date and time.
4. An appointment can be allocated only if the requested slot is available in that doctor's schedule.
5. Emergency patients receive the highest queue priority. Senior citizens (age 60 or above) receive the next priority. Other patients follow token order.
6. If no slot is available, the system rejects the allocation and does not create an appointment.
7. The sample subsidy policy gives eligible senior citizens a 20% discount. This is an explicit prototype assumption, not a rule supplied by the assignment.

## Justification
Patient, Doctor, Appointment and Bill are required because they represent separate real-world entities with different data and responsibilities. Specialised patient classes represent category-specific behaviour. ClinicService coordinates operations so that registration, scheduling and billing are not mixed into one large class.
