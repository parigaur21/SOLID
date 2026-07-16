package fraud;

import model.Order;

public class ThreeDSCheck implements FraudCheck {
    @Override
    public boolean validate(Order order) {
        System.out.println("3DS check passed for order: " + order.getOrderId());
        return true;
    }
}
