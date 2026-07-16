package fraud;

import model.Order;

public class CardCheck implements FraudCheck {
    @Override
    public boolean validate(Order order) {
        System.out.println("Card check passed for order: " + order.getOrderId());
        return true;
    }
}
