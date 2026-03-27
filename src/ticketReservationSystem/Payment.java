package ticketReservationSystem;

import java.time.LocalDateTime;

public class Payment {
    private String paymentId;
    private double amount;
    private PaymentMethod method;
    private LocalDateTime timestamp;
    private boolean isSuccessful;

    public Payment(double amount, PaymentMethod method) {
        this.paymentId = "PAY" + System.currentTimeMillis();
        this.amount = amount;
        this.method = method;
        this.timestamp = LocalDateTime.now();
        this.isSuccessful = false;
    }

    public boolean processPayment() {
        // Simulate payment processing
        this.isSuccessful = true; // Assume success for demo
        return isSuccessful;
    }

    public void refund() {
        // Implement refund logic
        System.out.println("Refund processed for payment: " + paymentId);
    }

    // Getters
    public String getPaymentId() { return paymentId; }
    public double getAmount() { return amount; }
    public boolean isSuccessful() { return isSuccessful; }
}
