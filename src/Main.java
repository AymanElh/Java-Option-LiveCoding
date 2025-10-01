//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        CustomerService customerService = new CustomerService();
        OrderService orderService = new OrderService();

        System.out.println(customerService.getCustomerEmailUpper(1));
        System.out.println(customerService.getCustomerEmailUpper(99));

        System.out.println(customerService.getCustomerCity(1));
        System.out.println(customerService.getCustomerCity(2));


        System.out.println(customerService.getPreimuimCustomerShippingInfo(1));
        System.out.println(customerService.getDefaultName(17));

        System.out.println(orderService.calculateFinalPrice(100));

        System.out.println(customerService.getCustomerShippingLabel(83));
    }
}