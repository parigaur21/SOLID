package model;

public class PaymentResult {
    private final boolean success;

    public PaymentResult(boolean success) {
        this.success = success;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getStatus() {
        return success ? "SUCCESS" : "FAILURE";
    }

    @Override
    public String toString() {
        return "PaymentResult{success=" + success + "}";
    }
}
