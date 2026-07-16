package provider;

import model.PaymentRequest;
import model.PaymentResult;

public class StripeProvider implements PaymentProvider, Refundable {
    @Override
    public PaymentResult charge(PaymentRequest request) {
        System.out.println("[Stripe] charging amount: " + request.getAmount());
        return new PaymentResult(true);
    }

    @Override
    public boolean isIdempotent() {
        return true;
    }

    @Override
    public void refund(double amount) {
        System.out.println("[Stripe] refunding: " + amount);
    }
}
