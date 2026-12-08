# Question 2 — Design Explanation and Requirements Evolution

## Part C — Design Explanation and Justification

### A. Pattern Identification

The two primary design patterns used in my refactored implementation are the Factory Method Pattern and the Singleton Pattern.

#### Factory Method Pattern

The Factory Method Pattern defines an abstraction for creating objects while allowing subclasses to determine which concrete objects to instantiate.

In my implementation, the `Document` interface defines the common `generate()` method. The `PDFDocument`, `WordDocument`, and `TextDocument` classes implement this interface and encapsulate their respective document generation behaviors.

The abstract `DocumentGenerator` class serves as the creator and defines the protected abstract factory method `createDocument()`. The `PDFGenerator`, `WordGenerator`, and `TextGenerator` classes serve as concrete creators by overriding this method to instantiate their corresponding document objects.

The `generate()` method in `DocumentGenerator` uses the factory method to obtain a `Document` object and invokes its generation behavior through the common interface. This allows document creation and document usage to remain separate.

#### Singleton Pattern

The Singleton Pattern ensures that a class maintains a single instance and provides a common point of access to that instance.

In my implementation, the `DocumentRegistry` class implements this pattern through a private static final `INSTANCE` field, a private constructor, and a public static `getInstance()` method.

The private constructor prevents application code from directly creating additional registry instances. The `getInstance()` method returns the same registry object whenever it is invoked. Additionally, the class is declared final to prevent subclassing.

Every `DocumentGenerator` obtains its registry reference through `DocumentRegistry.getInstance()`, ensuring that all generators share the same application-wide document count.

### B. Design Justification

#### Factory Method Justification

The original `DocumentGenerator` implementation used conditional statements to determine which type of document to generate. This tightly coupled the generation functionality to the supported document types and required modifying the existing class whenever a new document format was introduced.

The Factory Method Pattern improves this design by separating document creation from the common generation workflow. Each concrete generator is responsible for creating its corresponding document, while each concrete document is responsible for its own generation behavior.

I changed the original `generate(String type)` method to `generate()` because the concrete generator's type now determines which document is created. This eliminates the need to pass a document type as a string or evaluate document-type conditional statements.

This design improves adherence to the Open-Closed Principle because new document formats can be introduced by adding new document and generator classes without modifying existing creator implementations.

The `createDocument()` method is protected because document creation is an internal responsibility of the generator hierarchy rather than an operation that clients need to invoke directly.

I also declared the `generate()` method final to prevent subclasses from overriding the common generation workflow and potentially bypassing the required registry update. This ensures consistent generation and counting behavior across all concrete generators.

#### Singleton Justification

The original implementation created a separate `DocumentRegistry` for each `DocumentGenerator` instance. Consequently, each generator maintained an independent count rather than reporting the total number of documents generated throughout the application.

The Singleton Pattern resolves this issue by ensuring that all generators reference the same registry object. This centralizes responsibility for maintaining the document count and eliminates inconsistent counts between generators.

I selected eager initialization because the registry is lightweight and inexpensive to instantiate. This approach avoids the additional conditional logic associated with lazy initialization and provides a straightforward implementation.

The registry counter does not use synchronization because concurrent document generation is outside the scope of the application requirements.

### C. Interaction Between the Design Patterns

The Factory Method and Singleton patterns address separate responsibilities while working together through the `DocumentGenerator` class.

When a client invokes `generate()` on a concrete generator, the inherited method calls `createDocument()` to instantiate the appropriate document. The resulting object is accessed through the `Document` interface, and its `generate()` method is invoked polymorphically.

After successful generation, the generator invokes `recordDocument()` on the shared `DocumentRegistry` instance before returning the generation message.

The registry is updated only after the document generation method completes successfully. Therefore, an exception during document creation or generation does not increment the count.

Because every concrete generator inherits this workflow and references the same Singleton registry, each successful generation contributes exactly once to the application-wide count, regardless of the document type or generator instance.

Together, these patterns provide an extensible document creation mechanism and a centralized mechanism for maintaining consistent application-wide state.

## Part D — Requirements Evolution

To accommodate the introduction of HTML and CSV document formats, I would add four new classes to the existing implementation.

### New Document Classes

- `HTMLDocument`
- `CSVDocument`

Both classes would implement the existing `Document` interface and provide their own implementation of the `generate()` method.

The `HTMLDocument` class would return the message `"Generating HTML document"`, while the `CSVDocument` class would return `"Generating CSV document"`, following the existing document generation message convention.

### New Generator Classes

- `HTMLGenerator`
- `CSVGenerator`

Both classes would extend the existing abstract `DocumentGenerator` class and override the protected `createDocument()` method.

The `HTMLGenerator` factory method would return a new `HTMLDocument` instance, while the `CSVGenerator` factory method would return a new `CSVDocument` instance.

### Existing Implementation

No modifications would be necessary to the following existing classes or interfaces:

- `Document`
- `DocumentGenerator`
- `DocumentRegistry`
- `PDFDocument`
- `WordDocument`
- `TextDocument`
- `PDFGenerator`
- `WordGenerator`
- `TextGenerator`

The new generator classes would automatically inherit the existing `generate()` and `getDocumentCount()` methods from `DocumentGenerator`.

They would also automatically access the same Singleton `DocumentRegistry` instance through the inherited implementation. Consequently, successful HTML and CSV document generation would contribute to the same application-wide count as PDF, Word, and Text document generation.

I would extend `DocumentGeneratorTest.java` with additional tests to verify the new document generation messages and confirm that the new generators contribute to the shared registry count.

This extension demonstrates adherence to the Open-Closed Principle because the application can support additional document formats without modifying existing document creation or generation implementations.