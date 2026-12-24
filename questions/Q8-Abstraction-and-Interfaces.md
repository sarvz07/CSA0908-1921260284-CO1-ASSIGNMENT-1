# Q8 – Introduce Abstraction and Interfaces (4 marks)

`Patient` is abstract because it represents shared patient information and behaviour, but the system creates concrete patient categories. Its abstract `getCategory()` method requires each subclass to identify its category.

Interfaces define capabilities:
- `QueueEligible` requires `calculatePriority()`.
- `Notifiable` requires `sendNotification()`. It also has a default `notificationChannel()` method.
- `Payable` requires `calculateAmount()`.

A class can implement more than one interface. `Patient` implements both `QueueEligible` and `Notifiable`. `Bill` implements `Payable`.

An abstract class is useful for shared state and constructor logic. Interfaces are useful for contracts that can be implemented by unrelated classes. The default interface method provides a common notification channel without forcing every implementation to write the same method.
