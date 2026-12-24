# Q10 – Integrate, Test and Adapt the System (12 marks)

## Integrated prototype
The runnable prototype in `src/` covers:
1. Patient registration and unique token allocation.
2. Doctor availability and appointment allocation.
3. Queue selection using emergency and senior-citizen priority.
4. Bill generation using a fee-policy interface.
5. Tele-consultation appointment extension.
6. Subsidised fee policy for eligible senior patients.

## Test plan
The planned normal, boundary and invalid-input tests are in `tests/test-cases.md`. Execute them and record actual results before submission. The expected demonstration output is in `tests/expected-output.txt`.

## New requirements: impact analysis

| Requirement | Affected classes | Design response |
|---|---|---|
| Tele-consultation appointments | Appointment, ClinicService | Add `TeleConsultationAppointment` as a specialised Appointment with a meeting link |
| Subsidised fee for eligible patients | Bill, FeePolicy | Add `SubsidisedFeePolicy`; keep Bill dependent on the FeePolicy interface |

## Retain, modify or redesign?
Retain the existing Patient, Doctor, Appointment and Bill responsibilities. Extend Appointment with a specialised tele-consultation type and make billing use a fee-policy interface. A full redesign is unnecessary because the new requirements fit existing abstractions.

The fee policy is replaceable: `StandardFeePolicy` returns the full fee, while `SubsidisedFeePolicy` applies a discount to eligible patients. This avoids placing subsidy conditions throughout the Bill class.

## Evidence-based defence and limitations
The design separates appointment type from fee calculation and uses interfaces for replaceable policies. The supplied demonstration is designed to show two appointment types and both fee policies. The student must run the program and tests, record actual outcomes and attach terminal screenshots before claiming execution evidence.

Limitations:
- Data is held in memory and is lost when the program exits.
- The static token counter is not safe as a shared multi-branch or multi-server numbering service.
- The prototype does not include authentication, persistent payment processing or real video-call integration.
- The subsidy eligibility rule and discount rate are demonstration assumptions and must be confirmed by the health centre.
- For production financial calculations, use `BigDecimal` rather than `double`.
