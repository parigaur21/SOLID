package provider;

import model.PaymentRequest;
import model.PaymentResult;

public class StoreCreditProvider implements PaymentProvider {
    @Override
    public PaymentResult charge(PaymentRequest request) {
        System.out.println("[StoreCredit] using balance: " + request.getAmount());
        return new PaymentResult(true);
    }

    @Override
    public boolean isIdempotent() {
        return false;
    }
}
