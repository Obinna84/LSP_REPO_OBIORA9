# Question 1 — Design Explanation and Requirements Evolution

## Part C — Design Explanation and Justification

### A. Pattern Identification

The design pattern used in my refactored implementation is the Strategy Pattern. This pattern encapsulates different behaviors into separate classes and allows those behaviors to be selected and changed at runtime.

In my implementation, the `PaymentStrategy` interface defines the common `processPayment(double amount)` method. The `CreditCardPayment`, `PayPalPayment`, and `BankTransferPayment` classes implement this interface and encapsulate their respective payment-processing behaviors.

The `PaymentProcessor` class serves as the context. It maintains a reference to the currently selected `PaymentStrategy` object and uses a `HashMap` to associate payment type names with their corresponding strategies. The `setPaymentType()` method allows the client to change the active strategy at runtime, while the `processPayment()` method delegates payment processing to the selected strategy.

### B. Design Justification

I selected the Strategy Pattern because the original implementation contained conditional statements that determined which payment-processing behavior to execute. As additional payment methods were introduced, the original `processPayment()` method would become increasingly complex and require repeated modification.

The refactored implementation separates each payment-processing behavior into its own class, improving cohesion and reducing coupling between the `PaymentProcessor` and the individual payment implementations.

The design also improves adherence to the Open-Closed Principle because new payment behaviors can be introduced without modifying existing strategy classes or the `processPayment()` method. Although new strategies must be registered in the `PaymentProcessor` constructor, the actual payment-processing logic remains unchanged.

Additionally, the use of polymorphism allows the same `PaymentProcessor` instance to switch between payment methods at runtime. The refactored design preserves the original payment messages and behavior for zero and negative payment amounts while improving maintainability and extensibility.

A HashMap was chosen for the payment strategies because it allows for key based retrieval with a faster time complexity than other data structures like Arrays or ArrayLists

## Part D — Requirements Evolution

To accommodate Apple Pay and Google Pay, I would introduce two additional classes:

- `ApplePayPayment`
- `GooglePayPayment`

Both classes would implement the existing `PaymentStrategy` interface and provide their own implementation of the `processPayment(double amount)` method.

I would then modify the constructor of the `PaymentProcessor` class to register the new strategies in the existing `HashMap`:

```java
strategies.put("APPLEPAY", new ApplePayPayment());
strategies.put("GOOGLEPAY", new GooglePayPayment());
```

The `setPaymentType()` method would automatically support these additional payment types because it retrieves strategies from the map rather than using payment-type conditional statements.

No modifications would be necessary to the following:

- The `PaymentStrategy` interface.
- The `CreditCardPayment` class.
- The `PayPalPayment` class.
- The `BankTransferPayment` class.
- The `setPaymentType()` method.
- The `processPayment()` method.

I would also extend `PaymentProcessorTest.java` with additional tests to verify the new payment behaviors and runtime switching between existing and newly introduced payment types.

These changes demonstrate the extensibility of the Strategy Pattern because additional payment-processing behaviors can be introduced with minimal modifications to the existing system.