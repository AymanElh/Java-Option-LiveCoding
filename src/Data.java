import java.util.*;

public class Data {
    public static Map<Integer, Customer> customers = new HashMap<>();
    public static List<Order> orders = new ArrayList<>();

    static {
        Customer c1 = new Customer(1, "ayman", "ayman@gmail.com", true);
        c1.setAddress(new Address("agadir", "st", "3829"));

        Customer c2 = new Customer(2, "ali", "ali@gmail.com",false);

        Customer c3 = new Customer(3, "yassine", "yassine@gmail.com", true);
        c3.setAddress(new Address("tanger", "str", "38292"));

        Order o1 = new Order(1, 100, "pending", 150);
        Order o2 = new Order(2, 101, "delivered", 200);
        Order o3 = new Order(1, 102, "pending", 50);

        customers.put(c1.getId(), c1);
        customers.put(c2.getId(), c2);
        customers.put(c3.getId(), c3);

        orders.addAll(List.of(o1, o2, o3));
    }

    public static Optional<Customer> findCustomerById(int id) {
        return Optional.ofNullable(customers.get(id));
    }

    public static Optional<Order> findOrderById(int id) {
        return orders
                .stream()
                .filter((order) -> order.getOrderId() == id)
                .findFirst();
    }
}
