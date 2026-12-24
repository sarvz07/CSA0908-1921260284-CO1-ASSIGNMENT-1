# Q2 – Select Data Types and Represent the Data (4 marks)

| Data | Java type | Reason |
|---|---|---|
| Patient ID | `String` | IDs may contain letters and leading zeroes |
| Age | `int` | Whole-number years |
| Appointment date/time | `LocalDateTime` | Represents date and time together |
| Token number | `int` | Sequential whole number |
| Consultation fee | `BigDecimal` for production; `double` in this small demonstration | Money needs decimal precision; `double` is used here for introductory simplicity |
| Payment status | `boolean` or `enum PaymentStatus` | A boolean is enough for paid/unpaid; an enum is clearer if there are more states |

## Array representation

A jagged array can represent doctors and each doctor's slots:

```java
String[][] doctorSlots = {
    {"D01", "10:00", "10:30", "11:00"},
    {"D02", "09:30", "10:30"},
    {"D03", "12:00"}
};
```

Each row has a different number of time slots. A separate waiting-list array can store patient references:

```java
Patient[] waitingList = new Patient[50];
int waitingCount = 0;
```

The integrated program uses `List` collections because the number of patients and appointments can change at runtime. The jagged array above demonstrates the requested array design.

## Validation and conversion
- Read IDs as strings and reject blank values.
- Convert age using `Integer.parseInt()` and catch `NumberFormatException`.
- Parse date/time using `LocalDateTime.parse()` with a documented format.
- Reject negative fees and ages outside the accepted range.
- Check array bounds before inserting a patient; check whether a slot is already allocated.

## Precision and overflow risks
`double` cannot represent every decimal fraction exactly, so financial applications should use `BigDecimal` and a defined rounding rule. An `int` token counter can eventually overflow; a long-running system should use `long` or a database-generated identifier.

## Sample representation
Doctor D01 has slots 10:00, 10:30 and 11:00. Doctor D02 has slots 09:30 and 10:30. Patient P101 has age 25 and token 1.
