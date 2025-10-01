import java.util.Optional;

public class Customer {
    private int id;
    private String name;
    private String email;
    private Address address;
    private boolean isPremium;


    public Customer(int id, String name, String email, boolean isPremium) {
        this.id = id;
        this.name = name;
        this.isPremium = isPremium;
        this.email = email;
    }

    public Optional<Address> getAddress() {
        return Optional.ofNullable(address);
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public boolean isPremium() {
        return isPremium;
    }

    public void setPremium(boolean premium) {
        isPremium = premium;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
