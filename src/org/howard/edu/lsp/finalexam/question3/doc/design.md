# Question 3 — Part B: Proposed Improved Design Using CRC Cards

## Design Overview

The proposed design separates reservation information, business logic, persistence, confirmation, and workflow coordination into specialized collaborating objects.

Rather than maintaining facility and requester information directly within `ReservationProcessor`, the proposed design introduces dedicated domain classes that encapsulate the information associated with each entity.

Two approaches were considered for representing facility and requester categories:

- Generic `Facility` and `Requester` classes containing category-specific attributes, including hourly rates and discount rates.
- Abstract facility and requester classes with concrete subclasses representing each supported category.

The first approach was selected because the existing facility and requester categories differ primarily in their attribute values rather than their underlying calculation algorithms. Introducing separate subclasses for every category would add unnecessary complexity to the current design.

The proposed design therefore favors encapsulation and composition while allowing more specialized pricing abstractions to be introduced if future requirements justify them.

## CRC Card 1

**Class:** Facility

**Responsibilities:**

- Encapsulate the facility name, facility type, and hourly reservation rate.
- Provide controlled access to facility information.
- Maintain the appropriate hourly rate associated with the facility category.
- Ensure that supported facility categories are represented consistently and reject unsupported facility types.
- Preserve the existing hourly rates of $50 for classrooms, $100 for conference rooms, and $250 for auditoriums.

**Collaborators:**

- Reservation
- ReservationCostCalculator

## CRC Card 2

**Class:** Requester

**Responsibilities:**

- Encapsulate the requester's name, email address, requester type, and applicable discount rate.
- Provide controlled access to requester information.
- Maintain the discount rate associated with the requester category.
- Preserve the existing 50% student discount, 25% faculty discount, and absence of a discount for other requester categories.

**Collaborators:**

- Reservation
- ReservationCostCalculator

## CRC Card 3

**Class:** Reservation

**Responsibilities:**

- Represent an individual facility reservation.
- Maintain references to the associated Requester and Facility objects.
- Encapsulate the requested reservation duration in hours.
- Provide controlled access to reservation information required by collaborating objects.

**Collaborators:**

- Requester
- Facility
- ReservationProcessor
- ReservationCostCalculator
- ReservationRepository
- ConfirmationService

## CRC Card 4

**Class:** ReservationCostCalculator

**Responsibilities:**

- Determine the base reservation cost using the facility's hourly rate and reservation duration.
- Obtain the applicable discount rate from the requester.
- Apply the requester discount to the base reservation cost.
- Return the calculated total reservation cost.
- Perform cost calculations independently of persistence, confirmation, and workflow coordination.

**Collaborators:**

- Reservation
- Facility
- Requester

## CRC Card 5

**Class:** ReservationRepository (Interface)

**Responsibilities:**

- Define a common abstraction for storing reservation records.
- Specify the operation required to persist a reservation and its calculated total cost.
- Allow the reservation processor to request persistence without depending on a specific storage mechanism.

**Collaborators:**

- Reservation
- ReservationProcessor
- FileReservationRepository

## CRC Card 6

**Class:** FileReservationRepository

**Responsibilities:**

- Implement the ReservationRepository interface.
- Append reservation records to `reservations.txt`.
- Preserve the original record contents, including requester name, facility name, reservation duration, and total cost.
- Preserve the existing comma-separated record format.
- Manage file-writing operations and associated I/O exceptions.
- Encapsulate file-specific implementation details.

**Collaborators:**

- ReservationRepository
- Reservation
- Requester
- Facility

## CRC Card 7

**Class:** ConfirmationService

**Responsibilities:**

- Display reservation confirmation details, including requester name, facility name, reservation duration, and total cost.
- Obtain the requester's email address from the associated Requester object.
- Display the confirmation notification message using the requester's email address.
- Display the reservation processing timestamp when requested by the reservation processor.
- Encapsulate console output associated with reservation confirmation and processing.

**Collaborators:**

- Reservation
- Requester
- Facility
- ReservationProcessor

## CRC Card 8

**Class:** ReservationProcessor

**Responsibilities:**

- Coordinate the overall reservation processing workflow.
- Receive a Reservation object for processing.
- Delegate reservation cost calculations to ReservationCostCalculator.
- Request the display of reservation confirmation details through ConfirmationService.
- Delegate reservation persistence to ReservationRepository.
- Request the display of the confirmation notification and processing timestamp through ConfirmationService.
- Maintain the appropriate sequence of reservation processing operations without directly implementing pricing, file persistence, or console output.

**Collaborators:**

- Reservation
- ReservationCostCalculator
- ReservationRepository
- ConfirmationService

## Proposed Reservation Processing Workflow

1. A Reservation object associates a Requester, a Facility, and the requested reservation duration.
2. ReservationProcessor receives the Reservation object and delegates cost calculation to ReservationCostCalculator.
3. ReservationCostCalculator obtains the facility's hourly rate, the reservation duration, and the requester's discount rate to calculate the total reservation cost.
4. ReservationProcessor requests ConfirmationService to display the reservation confirmation details.
5. ReservationProcessor delegates persistence of the reservation and its total cost to ReservationRepository.
6. FileReservationRepository appends the reservation record to `reservations.txt`.
7. ReservationProcessor requests ConfirmationService to display the confirmation notification and processing timestamp.

This design preserves the functionality and processing sequence of the original implementation while distributing responsibilities among specialized collaborating objects.