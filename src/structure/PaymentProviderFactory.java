package structure;

import provider.PaypalProvider;
import provider.PaymentProvider;
import provider.StoreCreditProvider;
import provider.StripeProvider;
import provider.WalletProvider;

public class PaymentProviderFactory {
    public PaymentProvider getProvider(String type) {
        switch (type.toLowerCase()) {
            case "stripe":
                return new StripeProvider();
            case "paypal":
                return new PaypalProvider();
            case "wallet":
                return new WalletProvider();
            case "store":
                return new StoreCreditProvider();
            default:
                throw new IllegalArgumentException("Invalid provider: " + type);
        }
    }
}
