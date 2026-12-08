package org.howard.edu.lsp.finalexam.question1;

/**
 * Defines a common interface for payment-processing behaviors.
 */
public interface PaymentStrategy {

    /**
     * Processes a payment using the implemented payment method.
     *
     * @param amount the payment amount
     * @return the payment confirmation message
     */
    String processPayment(double amount);
}