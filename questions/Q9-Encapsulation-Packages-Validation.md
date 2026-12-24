# Q9 – Apply Encapsulation, Packages and Validation (6 marks)

## Package structure
- `model`: Patient, Doctor, Appointment, Bill, interfaces and patient subclasses.
- `service`: ClinicService, TokenGenerator and fee policies.
- `app`: Main application entry point.

## Access modifiers
- `private` fields protect object state.
- `public` constructors and methods provide controlled access.
- Package declarations separate responsibilities and prevent class-name conflicts.
- No field is made public merely for convenience.

## Validation examples
- Patient ID and name cannot be blank.
- Age must be from 0 through 120.
- Token number cannot be negative.
- Doctor consultation fee cannot be negative.
- Appointment ID, patient, doctor and date/time must be present.
- Duplicate patient IDs are rejected.
- A doctor cannot receive two appointments for the same slot.
- A subsidy rate must be between 0 and 1.

## How encapsulation protects state
External classes cannot directly modify private fields. They must call methods that validate values before changing the object. For example, `setAge(-2)` throws an exception and leaves the previous age unchanged. The doctor returns a copy of its available-slot list, so callers cannot directly modify its internal list.
