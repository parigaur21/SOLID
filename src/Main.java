import model.Order;
import service.CheckoutService;

public class Main {
    public static void main(String[] args) {
        Order order = new Order("ORD101", 1000);
        CheckoutService checkoutService = new CheckoutService();
        checkoutService.checkout(order);
    }
}
