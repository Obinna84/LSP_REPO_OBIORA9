# Question 3 — Part A: Object-Oriented Design Evaluation

## 1. Violation of the Single Responsibility Principle

The `ReservationProcessor` class violates the Single Responsibility Principle because it is responsible for several distinct aspects of the application.

Its `processReservation()` method determines facility hourly rates, calculates reservation costs, applies requester discounts, displays reservation confirmation details, writes reservation records to a file, and displays notification and processing timestamp messages.

Each of these responsibilities represents a different reason for the class to change. For example, modifying the reservation storage mechanism, introducing a new pricing policy, or changing the notification mechanism would all require modifications to the same class.

These responsibilities should be distributed among specialized classes so that changes to one aspect of the application do not unnecessarily affect unrelated functionality.

## 2. Poor Encapsulation and Information Hiding

The class declares all its instance variables as public, including `requesterName`, `requesterEmail`, `facilityName`, `facilityType`, `requesterType`, and `hours`.

This exposes the internal representation of reservation information directly to external classes. Other classes can access and modify this information without interacting through a controlled interface, creating unnecessary dependencies on the internal structure of `ReservationProcessor`.

Additionally, reservation data is stored directly within the class responsible for coordinating reservation processing. This combines the representation of a reservation with the operations performed on it.

A better design would encapsulate reservation information within appropriate domain objects and provide controlled access to their state.

## 3. Violation of the Open-Closed Principle

The existing implementation violates the Open-Closed Principle through its conditional facility pricing and requester discount logic.

The processReservation() method uses an if-else chain to determine hourly rates for classrooms, conference rooms, and auditoriums. A separate conditional structure applies discounts based on whether the requester is a student or faculty member.

Introducing additional facility types or requester categories would require modifying the existing processing method.

This makes the class difficult to extend without changing previously implemented functionality. A more extensible design would associate hourly rates with facility objects and discount rates with requester objects, allowing the reservation processing workflow to operate independently of specific categories.

Polymorphic pricing and discount strategies could also address this deficiency. However, because the existing categories differ only in numerical rates rather than calculation algorithms, encapsulating these values as object attributes would provide a simpler solution for the current requirements.

## 4. Tight Coupling and Violation of the Dependency Inversion Principle

The `ReservationProcessor` class is tightly coupled to specific implementation mechanisms.

For example, the method directly creates a `FileWriter` object and specifies `reservations.txt` as the storage destination. It also directly uses `System.out.println()` to display reservation details, notification messages, and processing timestamps.

These implementation details are embedded within the high-level reservation processing logic.

Consequently, changing the persistence or notification mechanism requires modifying the reservation processor itself.

The Dependency Inversion Principle suggests that high-level application logic should depend on abstractions rather than concrete implementation details. Introducing abstractions for reservation storage and notification would reduce these dependencies and allow their implementations to evolve independently.

## 5. Low Cohesion

The `ReservationProcessor` class exhibits low cohesion because it combines responsibilities that belong to different areas of the application.

Facility pricing and discount calculations represent business logic, writing reservation records represents data persistence, and displaying confirmation messages represents presentation and notification responsibilities.

Although these operations contribute to the overall reservation workflow, they do not need to be implemented within the same class.

Separating these responsibilities into specialized classes would improve cohesion by giving each class a more clearly defined purpose. The reservation processor could then focus on coordinating the workflow rather than implementing every individual operation.

## 6. Insufficient Object-Oriented Abstraction

The implementation represents facilities and requesters through individual string fields rather than dedicated domain objects.

For example, facilityName and facilityType logically describe a facility, while requesterName, requesterEmail, and requesterType logically describe a requester.

By storing these attributes directly within ReservationProcessor, the implementation fails to represent these entities as independent abstractions.

Furthermore, the processor contains knowledge of the hourly rates associated with each facility type and the discounts associated with each requester category.

Introducing dedicated Facility and Requester classes would allow these entities to encapsulate their respective information and provide controlled access to it. A separate Reservation class could then associate a facility and requester with a reservation duration.

## 7. Poor Responsibility Allocation

The existing implementation does not effectively follow the Information Expert principle, which suggests assigning responsibilities to objects that possess the information necessary to fulfill them.

The ReservationProcessor class maintains requester information, facility information, pricing rules, and reservation duration without distinguishing the entities to which this information belongs.

A facility object should maintain its own identifying information and hourly rate, while a requester object should maintain its identity, contact information, category, and applicable discount rate.

Similarly, a reservation object should represent the relationship between a requester, a facility, and the requested duration.

Assigning these responsibilities to appropriate domain objects would improve encapsulation, cohesion, and separation of concerns while reducing the amount of knowledge required by the reservation processor.

## Conclusion

The existing `ReservationProcessor` implementation concentrates reservation data, business logic, persistence, presentation, and notification responsibilities within a single class.

This results in poor encapsulation, low cohesion, tight coupling, and limited extensibility. The application would benefit from distributing responsibilities among specialized collaborating classes, encapsulating reservation information, and introducing abstractions for behaviors that may change independently.

These improvements would provide a more maintainable and extensible object-oriented design while preserving the application's existing functionality.