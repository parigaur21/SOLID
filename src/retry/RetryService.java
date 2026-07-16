package retry;

import model.PaymentRequest;
import model.PaymentResult;
import provider.PaymentProvider;

public class RetryService {
    public PaymentResult retry(PaymentProvider provider,
                               PaymentRequest request,
                               int maxRetries) {
        if (!provider.isIdempotent()) {
            System.out.println("Cannot retry: this payment method is not safe to repeat.");
            return new PaymentResult(false);
        }

        for (int attempt = 1; attempt <= maxRetries; attempt++) {
            System.out.println("Retry attempt " + attempt + " for " + request);
            PaymentResult result = provider.charge(request);
            if (result.isSuccess()) {
                System.out.println("Retry succeeded on attempt " + attempt);
                return result;
            }
        }

        System.out.println("All retry attempts failed.");
        return new PaymentResult(false);
    }
}
