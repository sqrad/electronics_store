import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseManager {

    private static final String URL = "jdbc:sqlite:electronics.db";

    static {
        try {
            Class.forName("org.sqlite.JDBC");
            createTables();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    private static void createTables() {

        try (Connection conn = getConnection();
             Statement st = conn.createStatement()) {

            // Categories
            st.execute("""
                CREATE TABLE IF NOT EXISTS Categories (
                    Id INTEGER PRIMARY KEY AUTOINCREMENT,
                    Name TEXT NOT NULL UNIQUE
                )
            """);

            // Products
            st.execute("""
                CREATE TABLE IF NOT EXISTS Products (
                    Id INTEGER PRIMARY KEY AUTOINCREMENT,
                    Name TEXT NOT NULL,
                    Price REAL NOT NULL,
                    CategoryId INTEGER,
                    FOREIGN KEY(CategoryId) REFERENCES Categories(Id)
                )
            """);

            // Customers
            st.execute("""
                CREATE TABLE IF NOT EXISTS Customers (
                    Id INTEGER PRIMARY KEY AUTOINCREMENT,
                    FullName TEXT NOT NULL
                )
            """);

            // Orders
            st.execute("""
                CREATE TABLE IF NOT EXISTS Orders (
                    Id INTEGER PRIMARY KEY AUTOINCREMENT,
                    CustomerId INTEGER,
                    CreatedAt TEXT DEFAULT CURRENT_TIMESTAMP,
                    FOREIGN KEY(CustomerId) REFERENCES Customers(Id)
                )
            """);

            // OrderItems
            st.execute("""
                CREATE TABLE IF NOT EXISTS OrderItems (
                    Id INTEGER PRIMARY KEY AUTOINCREMENT,
                    OrderId INTEGER,
                    ProductId INTEGER,
                    FOREIGN KEY(OrderId) REFERENCES Orders(Id),
                    FOREIGN KEY(ProductId) REFERENCES Products(Id)
                )
            """);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}