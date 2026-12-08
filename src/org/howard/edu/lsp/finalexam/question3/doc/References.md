# References — Question 3

## AI Resources

- **Tool:** OpenAI ChatGPT
- **Date:** December 7, 2026
- **Conversation URL:** https://chatgpt.com/share/6b174e57-be7c-83ea-8445-1dff5ad8a857

### Description of AI Assistance

ChatGPT was used to assist with the following aspects of Question 3:

#### Part A — Object-Oriented Design Evaluation

- Reviewing the examination requirements and grading rubric.
- Identifying the responsibilities of the supplied ReservationProcessor class.
- Evaluating the implementation using object-oriented design principles and heuristics.
- Identifying deficiencies involving the Single Responsibility Principle, Open-Closed Principle, Dependency Inversion Principle, encapsulation, cohesion, coupling, abstraction, and responsibility allocation.
- Connecting identified design deficiencies to specific aspects of the supplied Java implementation.
- Identifying the Information Expert principle as an additional consideration.
- Drafting and revising evaluation.md.

#### Part B — Proposed Improved Design Using CRC Cards

- Evaluating my initial proposal to extract Facility and Requester as independent domain classes.
- Comparing generic attribute-based domain classes with inheritance-based class hierarchies.
- Discussing the benefits of favoring composition over unnecessary inheritance.
- Developing a proposed architecture that separates domain representation, cost calculation, persistence, confirmation, and workflow coordination.
- Assisting in identifying the responsibilities and collaborators of the eight proposed classes and interfaces.
- Reviewing the proposed design against the functionality of the original implementation.
- Discussing the preservation of existing pricing rules, discounts, persistence behavior, confirmation messages, and processing sequence.
- Drafting design.md and its CRC cards.

#### Part C — Justification of Proposed Design

- Connecting the proposed CRC cards to the design deficiencies identified in Part A.
- Discussing the justification for generic Facility and Requester classes rather than specialized subclasses.
- Explaining the benefits of the ReservationRepository interface and the separation of persistence responsibilities.
- Discussing the decision to group confirmation-related output within ConfirmationService rather than introducing additional classes.
- Evaluating the proposed design in terms of encapsulation, cohesion, coupling, extensibility, maintainability, and testability.
- Drafting justification.md.
- Reviewing consistency across the three required design documents.

### Independent Design Contributions

My initial assessment identified that facility and requester information should be extracted from ReservationProcessor into independent domain objects.

I proposed generic Facility and Requester classes that encapsulate their associated attributes rather than maintaining these attributes directly within ReservationProcessor.

Following a comparison of attribute-based and inheritance-based approaches with ChatGPT, I selected the generic domain class approach because the existing facility and requester categories differ in attribute values rather than fundamental calculation behavior.

I also reviewed and agreed with the proposed decisions concerning persistence abstraction, confirmation responsibilities, and avoiding unnecessary design complexity.

## Internet Resources

No additional Internet resources were used during the documented AI-assisted workflow.

## Other External Resources

No additional external resources were used during the documented AI-assisted workflow.