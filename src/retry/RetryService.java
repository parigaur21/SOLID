package retry;

import model.PaymentRequest;
import model.PaymentResult;
import provider.PaymentProvider;

public class RetryService {
    public PaymentResult retry(PaymentProvider provider,
                               PaymentRequest request,
                               int maxRetries) {
        if (!provider.isIdempotent()) {
            System.out.println("Retry not allowed");
            return new PaymentResult(false);
        }

        for (int i = 1; i <= maxRetries; i++) {
            System.out.println("Retry attempt: " + i);
            PaymentResult result = provider.charge(request);
            if (result.isSuccess()) {
                return result;
            }
        }

        return new PaymentResult(false);
    }
}
