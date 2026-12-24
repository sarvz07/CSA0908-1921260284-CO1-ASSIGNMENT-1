# Q7 – Override Behaviour and Use Polymorphism (4 marks)

## Overriding
`Patient.calculatePriority()` provides the common rule: senior citizens receive priority 2 and other patients priority 1. `EmergencyPatient.calculatePriority()` overrides it and returns 3. The `@Override` annotation asks the compiler to verify that the method correctly overrides a parent method.

## Runtime polymorphism and dynamic dispatch

```java
Patient[] patients = {
    new WalkInPatient("P1", "Asha", 25),
    new EmergencyPatient("P2", "Ravi", 40)
};

for (Patient patient : patients) {
    System.out.println(patient.calculatePriority());
}
```

The reference type is `Patient`, but the object type determines the method implementation at runtime. For the second array element, Java calls `EmergencyPatient.calculatePriority()` and returns 3.

## Overloading
Overloading means methods have the same name but different parameter lists. The two `Patient` constructors demonstrate constructor overloading. Overload resolution is performed at compile time.

## Object methods and final
- `equals()` defines logical equality between objects. The default implementation from `Object` compares object identity unless overridden.
- `hashCode()` should be overridden consistently with `equals()`: equal objects must have equal hash codes.
- `final` prevents a class from being extended, a method from being overridden or a variable from being reassigned, depending on where it is used. The patient ID is final because it should not change after construction.
