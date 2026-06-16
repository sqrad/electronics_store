import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Order {

    private int id;
    private Customer customer;
    private List<Product> products;
    private LocalDateTime createdAt;

    public Order(Customer customer) {

        this.customer = customer;
        this.products = new ArrayList<>();
        this.createdAt = LocalDateTime.now();
    }

    public Order(int id,
                 Customer customer,
                 LocalDateTime createdAt) {

        this.id = id;
        this.customer = customer;
        this.createdAt = createdAt;
        this.products = new ArrayList<>();
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public void removeProduct(Product product) {
        products.remove(product);
    }

    public double getTotalPrice() {

        double total = 0;

        for (Product product : products) {
            total += product.getPrice();
        }

        return total;
    }

    public int getProductsCount() {
        return products.size();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public List<Product> getProducts() {
        return products;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @Override
    public String toString() {

        return "Замовлення №" +
                id +
                ", покупець: " +
                customer.getFullName() +
                ", товарів: " +
                products.size() +
                ", сума: " +
                getTotalPrice() +
                " грн";
    }
}

