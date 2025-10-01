import javax.swing.text.html.Option;
import java.util.Optional;

public class CustomerService {

    public String getCustomerEmailUpper(int customerId) {
//        Customer customer = Data.findCustomerById(customerId);
//        if(customer != null) {
//            String email = customer.getEmail();
//            if(email != null) {
//                return email.toUpperCase();
//            }
//        }
        return Data.findCustomerById(customerId)
                .map((c) -> c.getEmail()) // Option<String>
                .map(c -> c.toUpperCase())
                .orElse("No customer found");
    }

    public String getCustomerCity(int customerId) {
        return Data.findCustomerById(customerId)
                .flatMap(c -> c.getAddress())
                .map(c -> c.getCity())
                .orElse("no customer");
    }

    public String getPreimuimCustomerShippingInfo(int customerId) {
        return Data.findCustomerById(customerId)
                .filter((c) -> c.isPremium())
                .flatMap(customer -> customer.getAddress())
                .map((address) -> address.toString())
                .orElse("No customer found");
    }

    public String getCustomerShippingLabel(int id) {
        String result =  Data.findCustomerById(id)
                .flatMap(customer -> {
                    String name = customer.getName();
                    Optional<Address> addr = customer.getAddress();
                    if(addr.isPresent()) {
                        return Optional.of(String.format("Name: %s Address Info: %s %s",
                                name, customer.getAddress().get().getCity(), customer.getAddress().get().getStreet()));
                    } else {
                        return Optional.of(String.format("Name: %s", name));
                    }
                })
                .orElse("no customer");

        // Another result
        return Data.findCustomerById(id)
                .filter(customer -> customer.getAddress().isPresent())
                .map((c -> {
                    return String.format(
                            "ship to \n %s %s %s %s",
                            c.getName(),
                            c.getAddress().get().getCity(),
                            c.getAddress().get().getStreet(),
                            c.getAddress().get().getZipCode()
                    );
                }))
                .orElse("No customer or customer");

    }

    public String getDefaultName(int customerId) {
        return Data.findCustomerById(customerId)
                .map(c -> c.getName())
                .orElse(defaultName());
    }

    public String defaultName() {
        System.out.println("default");
        return "guest user";
    }

}
