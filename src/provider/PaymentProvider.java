package provider;

import model.PaymentRequest;
import model.PaymentResult;

public interface PaymentProvider {
    PaymentResult charge(PaymentRequest request);

    /**
     * Some payment methods are safe to retry without creating a duplicate charge.
     * This method tells the caller whether retry is safe for this provider.
     */
    boolean isIdempotent();
}
