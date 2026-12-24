# Q6 – Build an Inheritance Hierarchy (4 marks)

The model uses an abstract `Patient` parent class and three specialised subclasses: `WalkInPatient`, `AppointmentPatient` and `EmergencyPatient`.

```text
                 Patient (abstract)
                 /       |        \\
                /        |         \\
       WalkInPatient  AppointmentPatient  EmergencyPatient
```

Common inherited fields are patient ID, name, age and token number. The subclasses provide their category. `EmergencyPatient` overrides `calculatePriority()` to return the highest priority.

Each subclass constructor calls `super(...)`. Java executes the parent constructor before the subclass constructor so that common state is initialised first.

## Inheritance or composition?
Inheritance is appropriate for the stable "is-a patient" relationship and shared patient fields. Priority can change independently of patient category, so a larger system could model priority as a composed strategy/policy instead of creating a subclass for every possible priority. This avoids a growing class hierarchy when new priority rules are introduced.
