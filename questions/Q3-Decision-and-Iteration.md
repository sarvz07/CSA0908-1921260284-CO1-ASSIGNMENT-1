# Q3 – Develop the Decision and Iteration Logic (4 marks)

## (a) Allocate the next available appointment slot

```text
BEGIN
    INPUT doctor, requestedDateTime
    IF doctor is NULL OR requestedDateTime is NULL THEN
        DISPLAY "Invalid appointment details"
        RETURN
    END IF

    SET slotFound = FALSE
    FOR each slot IN doctor.availableSlots
        IF slot equals requestedDateTime THEN
            SET slotFound = TRUE
            BREAK
        END IF
    END FOR

    IF slotFound equals FALSE THEN
        DISPLAY "No slot available"
        RETURN
    END IF

    IF another appointment exists for same doctor and dateTime THEN
        DISPLAY "Appointment conflict"
        RETURN
    END IF

    CREATE appointment
    REMOVE requestedDateTime from doctor's available slots
    DISPLAY "Appointment allocated"
END
```

## (b) Select the next patient from the waiting queue

```text
BEGIN
    IF waitingQueue is empty THEN
        DISPLAY "Queue is empty"
        RETURN NULL
    END IF

    SET selectedPatient = patient with highest priority
    IF priorities are equal THEN
        SELECT the patient with the smallest token number
    END IF

    REMOVE selectedPatient from waitingQueue
    RETURN selectedPatient
END
```

## Decision and loop statements
- `if-else` handles conditions such as valid/invalid input and available/unavailable slots.
- `switch` selects the patient category during registration.
- `break` exits a loop after the required slot is found.
- `continue` can skip an unavailable slot while scanning a schedule; it is not required in the final allocation method.
- `return` exits a method when input is invalid, no slot exists or the queue is empty.

The loops terminate because the slot scan visits a finite list and the queue selection is performed only when the queue is non-empty. Boundary cases include an empty schedule, a full waiting list, a null input and a conflicting appointment.
