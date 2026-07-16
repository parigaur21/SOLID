package model;

public class PaymentRequest {
    private final double amount;

    public PaymentRequest(double amount) {
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }

    @Override
    public String toString() {
        return "PaymentRequest{amount=" + amount + "}";
    }
}
