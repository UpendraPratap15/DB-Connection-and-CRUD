
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnect {
    public static Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/testdb"; // Use PostgreSQL URL if needed
        String user = "root";
        String password = "root";
        return DriverManager.getConnection(url, user, password);
    }
}
