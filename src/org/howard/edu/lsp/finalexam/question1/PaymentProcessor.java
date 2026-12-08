package org.howard.edu.lsp.finalexam.question1;

import java.util.HashMap;
import java.util.Map;
import java.util.Locale;

/**
 * Processes payments by delegating to a selected payment strategy.
 * Allows payment-processing behavior to change at runtime.
 */
public class PaymentProcessor {

    private final Map<String, PaymentStrategy> strategies;
    private PaymentStrategy currentStrategy;

    /**
     * Constructs a payment processor with the supported
     * payment strategies and no initially selected payment type.
     */
    public PaymentProcessor() {
        strategies = new HashMap<>();

        strategies.put("CREDIT", new CreditCardPayment());
        strategies.put("PAYPAL", new PayPalPayment());
        strategies.put("BANK", new BankTransferPayment());
    }

    /**
     * Selects the payment strategy to use for subsequent payments.
     * Payment type names are case-insensitive.
     *
     * @param paymentType the requested payment type
     * @throws IllegalArgumentException if the payment type is unsupported
     */
    public void setPaymentType(String paymentType) {
        if (paymentType == null) {
            throw new IllegalArgumentException("Unsupported payment type");
        }

        PaymentStrategy strategy =
                strategies.get(paymentType.toUpperCase(Locale.ROOT));

        if (strategy == null) {
            throw new IllegalArgumentException("Unsupported payment type");
        }

        currentStrategy = strategy;
    }

    /**
     * Processes a payment using the currently selected strategy.
     *
     * @param amount the payment amount
     * @return the payment confirmation message
     * @throws IllegalStateException if no payment type has been selected
     */
    public String processPayment(double amount) {
        if (currentStrategy == null) {
            throw new IllegalStateException("No payment type selected");
        }

        return currentStrategy.processPayment(amount);
    }
}