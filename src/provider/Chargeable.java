package provider;

import model.PaymentRequest;
import model.PaymentResult;

public interface Chargeable {
    PaymentResult charge(PaymentRequest request);
}
