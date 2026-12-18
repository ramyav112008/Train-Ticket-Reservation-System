import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
        "jdbc:mysql://localhost:3306/train_reservation_system";

    private static final String USER = "root";

    // Replace with your MySQL root password
    private static final String PASSWORD = "r1a1m***";

    public static Connection getConnection() {

        try {
            Connection connection = DriverManager.getConnection(
                URL, USER, PASSWORD
            );

            System.out.println("Database connected successfully!");

            return connection;

        } catch (SQLException e) {

            System.out.println("Database connection failed!");
            e.printStackTrace();

            return null;
        }
    }
}