import java.util.Optional;

public class OrderService {
    public double calculateFinalPrice(int orderId) {
        return Data.findOrderById(orderId)
                .filter(order -> order.getStatus() == "pending")
                .map(o -> {
                    Optional<Customer> c = Data.findCustomerById(o.getOrderId());
                    boolean isPremium = c.map(Customer::isPremium).orElse(false);
                    double discount = isPremium ? o.getTotal() * 0.10 : 0.0;

                    return o.getTotal() - discount;
                })
                .orElse(0.0);
    }
}
