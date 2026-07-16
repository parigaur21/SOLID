package provider;

import model.PaymentRequest;
import model.PaymentResult;

public class PaypalProvider implements PaymentProvider, Refundable {
    @Override
    public PaymentResult charge(PaymentRequest request) {
        System.out.println("PayPal charged: " + request.getAmount());
        return new PaymentResult(true);
    }

    @Override
    public boolean isIdempotent() {
        return true;
    }

    @Override
    public void refund(double amount) {
        System.out.println("PayPal refund: " + amount);
    }
}
