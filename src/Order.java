public class Order {
    private int orderId;
    private int customerId;
    private double total;
    private String status;
    public Order(int customerId, int orderId, String status, double total) {
        this.customerId = customerId;
        this.orderId = orderId;
        this.status = status;
        this.total = total;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }
}
