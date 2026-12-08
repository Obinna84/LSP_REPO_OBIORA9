# Question 3 — Part C: Justification of Proposed Design

## 1. Improved Responsibility Allocation and Cohesion

The proposed design improves upon the original implementation by distributing responsibilities among specialized collaborating classes.

In the original implementation, ReservationProcessor was responsible for maintaining reservation information, calculating costs, applying discounts, writing reservation records, and displaying confirmation messages.

In the proposed design, ReservationCostCalculator handles pricing calculations, FileReservationRepository handles persistence, and ConfirmationService handles confirmation-related output. ReservationProcessor is responsible primarily for coordinating these operations.

This separation improves adherence to the Single Responsibility Principle because each class has a more clearly defined purpose and fewer independent reasons to change. It also improves cohesion by grouping closely related responsibilities within the same class.

## 2. Improved Encapsulation and Domain Representation

The introduction of Facility, Requester, and Reservation addresses the poor encapsulation and insufficient abstraction identified in the original implementation.

Rather than exposing individual public fields within ReservationProcessor, the proposed design assigns information to the objects it logically describes.

Facility encapsulates the facility name, category, and hourly rate. Requester encapsulates the requester's name, email address, category, and discount rate. Reservation maintains references to these objects and encapsulates the requested reservation duration.

This follows the Information Expert principle by assigning information and associated responsibilities to the appropriate domain objects.

It also separates the representation of reservation information from the workflow responsible for processing it. Consequently, ReservationProcessor no longer needs to maintain the internal attributes of every entity involved in a reservation.

## 3. Improved Extensibility and Adherence to the Open-Closed Principle

The original implementation uses conditional statements within processReservation() to determine facility hourly rates and requester discounts. Introducing additional categories would require modifying this central processing method.

The proposed design associates hourly rates with Facility objects and discount rates with Requester objects. ReservationCostCalculator obtains these values from the corresponding objects and applies a common calculation formula.

This allows additional facility and requester categories to be accommodated without modifying the reservation processing workflow or the cost calculation algorithm. The appropriate rates would instead be established when the domain objects are constructed or configured.

Although introducing new categories may still require changes to category configuration or initialization logic, those changes would no longer affect the central reservation processing functionality.

This improves adherence to the Open-Closed Principle by isolating the aspects of the application that are expected to change.

## 4. Favoring Composition Over Unnecessary Inheritance

Two approaches were considered for representing facility and requester categories.

The first approach involved defining generic Facility and Requester classes that encapsulate category-specific attributes. The second involved defining abstract base classes with concrete subclasses representing individual facility and requester categories.

I selected the first approach because the existing categories differ in their attribute values rather than their underlying behavior. Every facility follows the same base cost calculation, regardless of its hourly rate, and every requester follows the same discount calculation, regardless of the applicable discount rate.

Introducing separate subclasses for classrooms, conference rooms, auditoriums, students, and faculty members would therefore add complexity without providing a substantial benefit under the current requirements.

The proposed design also favors composition by allowing Reservation to maintain references to Facility and Requester objects rather than combining their attributes within a single processing class.

If future requirements introduce fundamentally different pricing or discount algorithms, polymorphic pricing strategies or specialized subclasses could be considered. However, the current design avoids introducing abstractions that are not yet necessary.

## 5. Reduced Coupling and Improved Dependency Management

The original ReservationProcessor directly depends on FileWriter and a specific file destination, reservations.txt. This couples high-level reservation processing to a particular persistence mechanism.

The proposed ReservationRepository interface introduces an abstraction between reservation processing and data persistence. FileReservationRepository implements this interface and encapsulates the details of writing reservation records to a file.

ReservationProcessor can therefore depend on the ReservationRepository abstraction rather than directly depending on FileReservationRepository or FileWriter.

This improves adherence to the Dependency Inversion Principle and allows alternative persistence implementations, such as database storage, to be introduced without modifying the central reservation processing workflow.

Similarly, ConfirmationService encapsulates the console output previously implemented directly within ReservationProcessor. Although the proposed processor still depends on a concrete ConfirmationService, it no longer contains the implementation details of confirmation-related output.

This reduces coupling without introducing an additional interface for a service that currently has only one required implementation.

## 6. Separation of Concerns Without Unnecessary Complexity

The proposed design separates domain representation, business logic, persistence, presentation, and workflow coordination.

However, not every operation requires its own class. For example, separate presentation, notification, and logging classes were considered but were not introduced because the original application performs these operations through console output associated with reservation processing.

ConfirmationService groups these related output responsibilities while keeping them separate from pricing and persistence.

The original application displays a message indicating that a confirmation is being sent to the requester rather than implementing actual email delivery. The proposed design preserves this behavior instead of introducing functionality beyond the original requirements.

If future requirements introduce actual email delivery, alternative notification channels, or more sophisticated logging, these responsibilities could be separated further.

## 7. Improved Maintainability and Testability

The distribution of responsibilities makes individual components easier to understand, maintain, and test independently.

For example, ReservationCostCalculator could be tested using different facility rates, requester discounts, and reservation durations without performing file-writing operations or displaying confirmation messages.

FileReservationRepository could be evaluated independently to verify that reservation records are stored in the required format.

The ReservationRepository abstraction would also allow alternative implementations to be supplied when testing ReservationProcessor, reducing the need for tests to interact with the file system.

These improvements result from the increased cohesion and reduced coupling of the proposed classes.

## Conclusion

The proposed design addresses the deficiencies identified in Part A by improving encapsulation, responsibility allocation, cohesion, extensibility, and dependency management.

The CRC cards establish clearly defined responsibilities and collaborations while preserving the original application's pricing rules, reservation record format, confirmation messages, and processing sequence.

The design applies object-oriented principles where they provide meaningful benefits while avoiding unnecessary inheritance and excessive abstraction. Consequently, the proposed architecture provides a more maintainable, extensible, and understandable foundation for future development.