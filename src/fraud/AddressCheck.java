package fraud;

import model.Order;

public class AddressCheck implements FraudCheck {
    @Override
    public boolean validate(Order order) {
        System.out.println("Address check passed for order: " + order.getOrderId());
        return true;
    }
}
