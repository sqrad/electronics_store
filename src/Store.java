
import java.sql.*;
import java.util.ArrayList;
import java.util.Comparator;

public class Store {

    private ArrayList<Product> products;
    private ArrayList<Category> categories;

    public Store() {

        products = new ArrayList<>();
        categories = new ArrayList<>();

        loadCategories();
        loadProducts();
    }

    // =========================
    // PRODUCTS
    // =========================

    public void loadProducts() {

        products.clear();

        String sql =
                """
                SELECT
                    p.Id,
                    p.Name,
                    p.Price,
                    c.Id AS CategoryId,
                    c.Name AS CategoryName
                FROM Products p
                INNER JOIN Categories c
                    ON p.CategoryId = c.Id
                ORDER BY p.Name
                """;

        try (
                Connection conn =
                        DatabaseManager.getConnection();

                Statement statement =
                        conn.createStatement();

                ResultSet rs =
                        statement.executeQuery(sql)
        ) {

            while (rs.next()) {

                Category category =
                        new Category(
                                rs.getInt("CategoryId"),
                                rs.getString("CategoryName")
                        );

                Product product =
                        new Product(
                                rs.getInt("Id"),
                                rs.getString("Name"),
                                rs.getDouble("Price"),
                                category
                        );

                products.add(product);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void addProduct(Product p) {

        String sql = "INSERT INTO Products(Name, Price, CategoryId) VALUES(?,?,?)";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getName());
            ps.setDouble(2, p.getPrice());
            ps.setInt(3, p.getCategory().getId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        loadProducts();
    }

    public void updateProduct(Product product) {

        String sql =
                """
                UPDATE Products
                SET Name = ?,
                    Price = ?,
                    CategoryId = ?
                WHERE Id = ?
                """;

        try (
                Connection conn =
                        DatabaseManager.getConnection();

                PreparedStatement ps =
                        conn.prepareStatement(sql)
        ) {

            ps.setString(
                    1,
                    product.getName()
            );

            ps.setDouble(
                    2,
                    product.getPrice()
            );

            ps.setInt(
                    3,
                    product.getCategory().getId()
            );

            ps.setInt(
                    4,
                    product.getId()
            );

            ps.executeUpdate();

            loadProducts();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void deleteProduct(int productId) {

        String sql =
                "DELETE FROM Products WHERE Id = ?";

        try (
                Connection conn =
                        DatabaseManager.getConnection();

                PreparedStatement ps =
                        conn.prepareStatement(sql)
        ) {

            ps.setInt(1, productId);

            ps.executeUpdate();

            loadProducts();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public Product getProductById(int id) {

        for (Product product : products) {

            if (product.getId() == id) {
                return product;
            }
        }

        return null;
    }

    public ArrayList<Product> getProducts() {
        return products;
    }

    // =========================
    // SEARCH
    // =========================

    public ArrayList<Product> searchProducts(
            String keyword) {

        ArrayList<Product> result =
                new ArrayList<>();

        for (Product product : products) {

            if (product.getName()
                    .toLowerCase()
                    .contains(keyword.toLowerCase())) {

                result.add(product);
            }
        }

        return result;
    }

    // =========================
    // SORTING
    // =========================

    public void sortByPriceAsc() {

        products.sort(
                Comparator.comparingDouble(
                        Product::getPrice
                )
        );
    }

    public void sortByPriceDesc() {

        products.sort(
                (p1, p2) ->
                        Double.compare(
                                p2.getPrice(),
                                p1.getPrice()
                        )
        );
    }

    public void sortByName() {

        products.sort(
                Comparator.comparing(
                        Product::getName
                )
        );
    }

    // =========================
    // CATEGORIES
    // =========================

    public void loadCategories() {

        categories.clear();

        String sql =
                """
                SELECT
                    Id,
                    Name
                FROM Categories
                ORDER BY Name
                """;

        try (
                Connection conn =
                        DatabaseManager.getConnection();

                Statement statement =
                        conn.createStatement();

                ResultSet rs =
                        statement.executeQuery(sql)
        ) {

            while (rs.next()) {

                categories.add(
                        new Category(
                                rs.getInt("Id"),
                                rs.getString("Name")
                        )
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void addCategory(String name) {

        String sql = "INSERT INTO Categories(Name) VALUES(?)";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        loadCategories();
    }

    public ArrayList<Category> getCategories() {
        return categories;
    }

    public Category getCategoryById(int id) {

        for (Category category : categories) {

            if (category.getId() == id) {
                return category;
            }
        }

        return null;
    }

    public ArrayList<Product> filterByCategory(
            Category category) {

        ArrayList<Product> result =
                new ArrayList<>();

        for (Product product : products) {

            if (product.getCategory()
                    .getId() == category.getId()) {

                result.add(product);
            }
        }

        return result;
    }

    // =========================
    // STATISTICS
    // =========================

    public int getProductsCount() {

        return products.size();
    }

    public double getTotalProductsPrice() {

        double total = 0;

        for (Product product : products) {

            total += product.getPrice();
        }

        return total;
    }

    public Product getMostExpensiveProduct() {

        if (products.isEmpty()) {
            return null;
        }

        Product max = products.get(0);

        for (Product product : products) {

            if (product.getPrice()
                    > max.getPrice()) {

                max = product;
            }
        }

        return max;
    }
    private void loadOrderItems(Order order) {

        String sql = """
        SELECT
            p.Id,
            p.Name,
            p.Price,
            c.Id AS CategoryId,
            c.Name AS CategoryName
        FROM OrderItems oi
        INNER JOIN Products p
            ON oi.ProductId = p.Id
        INNER JOIN Categories c
            ON p.CategoryId = c.Id
        WHERE oi.OrderId = ?
        """;

        try (
                Connection conn = DatabaseManager.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setInt(1, order.getId());

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Category category =
                        new Category(
                                rs.getInt("CategoryId"),
                                rs.getString("CategoryName")
                        );

                Product product =
                        new Product(
                                rs.getInt("Id"),
                                rs.getString("Name"),
                                rs.getDouble("Price"),
                                category
                        );

                order.addProduct(product);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public ArrayList<Order> getOrders() {

        ArrayList<Order> orders = new ArrayList<>();

        String sql = """
        SELECT
            o.Id,
            o.CreatedAt,
            c.Id AS CustomerId,
            c.FullName
        FROM Orders o
        INNER JOIN Customers c
            ON o.CustomerId = c.Id
        ORDER BY o.Id DESC
        """;

        try (
                Connection conn = DatabaseManager.getConnection();
                Statement st = conn.createStatement();
                ResultSet rs = st.executeQuery(sql)
        ) {

            while (rs.next()) {

                Customer customer =
                        new Customer(
                                rs.getInt("CustomerId"),
                                rs.getString("FullName")
                        );

                Order order =
                        new Order(
                                rs.getInt("Id"),
                                customer,
                                java.time.LocalDateTime.parse(
                                        rs.getString("CreatedAt")
                                                .replace(" ", "T")
                                )
                        );

                loadOrderItems(order);

                orders.add(order);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return orders;
    }
    public void saveOrder(Order order) {

        try (Connection conn = DatabaseManager.getConnection()) {

            conn.setAutoCommit(false);

            // Customer
            PreparedStatement ps1 =
                    conn.prepareStatement(
                            "INSERT INTO Customers(FullName) VALUES(?)",
                            Statement.RETURN_GENERATED_KEYS
                    );

            ps1.setString(1, order.getCustomer().getFullName());
            ps1.executeUpdate();

            ResultSet rs1 = ps1.getGeneratedKeys();
            rs1.next();
            int customerId = rs1.getInt(1);

            // Order
            PreparedStatement ps2 =
                    conn.prepareStatement(
                            "INSERT INTO Orders(CustomerId) VALUES(?)",
                            Statement.RETURN_GENERATED_KEYS
                    );

            ps2.setInt(1, customerId);
            ps2.executeUpdate();

            ResultSet rs2 = ps2.getGeneratedKeys();
            rs2.next();
            int orderId = rs2.getInt(1);

            // Items
            PreparedStatement ps3 =
                    conn.prepareStatement(
                            "INSERT INTO OrderItems(OrderId, ProductId) VALUES(?,?)"
                    );

            for (Product p : order.getProducts()) {
                ps3.setInt(1, orderId);
                ps3.setInt(2, p.getId());
                ps3.addBatch();
            }

            ps3.executeBatch();

            conn.commit();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public double getOrdersTotalSum() {

        double total = 0;

        for (Order order : getOrders()) {
            total += order.getTotalPrice();
        }

        return total;
    }
    public int getOrdersCount() {

        String sql =
                "SELECT COUNT(*) FROM Orders";

        try (
                Connection connection =
                        DatabaseManager.getConnection();

                Statement statement =
                        connection.createStatement();

                ResultSet rs =
                        statement.executeQuery(sql)
        ) {

            if (rs.next()) {

                return rs.getInt(1);
            }

        } catch (Exception ex) {

            ex.printStackTrace();
        }

        return 0;
    }
}

