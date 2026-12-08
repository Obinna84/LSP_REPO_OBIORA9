package org.howard.edu.lsp.finalexam.question1;

/**
 * Implements payment processing for credit card payments.
 */
public class CreditCardPayment implements PaymentStrategy {

    /**
     * Processes a credit card payment.
     *
     * @param amount the payment amount
     * @return the credit card payment message
     */
    @Override
    public String processPayment(double amount) {
        return "Credit Card payment: $" + amount;
    }
}