package provider;

import model.PaymentRequest;
import model.PaymentResult;

public class WalletProvider implements PaymentProvider {
    @Override
    public PaymentResult charge(PaymentRequest request) {
        System.out.println("[Wallet] charging amount: " + request.getAmount());
        return new PaymentResult(true);
    }

    @Override
    public boolean isIdempotent() {
        return false;
    }
}
