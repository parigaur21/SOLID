package provider;

import model.PaymentRequest;
import model.PaymentResult;

public class StoreCreditProvider implements PaymentProvider {
    @Override
    public PaymentResult charge(PaymentRequest request) {
        System.out.println("Store credit used: " + request.getAmount());
        return new PaymentResult(true);
    }

    @Override
    public boolean isIdempotent() {
        return false;
    }
}
