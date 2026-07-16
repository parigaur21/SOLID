package provider;

import model.PaymentRequest;
import model.PaymentResult;

public interface PaymentProvider {
    PaymentResult charge(PaymentRequest request);
    boolean isIdempotent();
}
