# Test Cases



| ID | Test | Input / condition | Expected result | Actual result |
|---|---|---|---|---|
| T01 | Normal registration | P101, Arun, age 25, walkin | Patient registered and unique token assigned | Pending student run |
| T02 | Duplicate ID | Register P101 again | Reject with duplicate-ID message | Pending student run |
| T03 | Invalid age | Age -1 | Reject with validation exception | Pending student run |
| T04 | Blank ID | Empty patient ID | Reject with validation exception | Pending student run |
| T05 | Normal appointment | Doctor D01, available slot | Appointment allocated | Pending student run |
| T06 | Unavailable slot | Slot not in doctor's availability | Reject; no appointment created | Pending student run |
| T07 | Appointment conflict | Same doctor and same date/time twice | Reject second appointment | Pending student run |
| T08 | Emergency queue priority | Emergency and ordinary patients waiting | Emergency patient selected first | Pending student run |
| T09 | Senior priority | Senior and ordinary patients waiting | Senior ranks above ordinary patient | Pending student run |
| T10 | Standard fee | Base fee Rs. 500 | Rs. 500 | Pending student run |
| T11 | Subsidised fee | Eligible senior, 20% discount on Rs. 500 | Rs. 400 | Pending student run |
| T12 | Invalid fee | Negative consultation fee | Reject with validation exception | Pending student run |
| T13 | Tele-consultation | Valid slot and meeting link | Tele-consultation appointment created | Pending student run |
| T14 | Invalid meeting link | Blank meeting link | Reject with validation exception | Pending student run |
| T15 | Empty queue | Request next patient after queue is empty | Return null | Pending student run |


