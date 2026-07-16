package fraud;

import model.Order;

public interface FraudCheck {
    boolean validate(Order order);
}
