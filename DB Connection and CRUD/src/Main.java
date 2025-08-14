import java.sql.*;

public class Main {
    public static void addUser(String name, String email) throws SQLException {
        String sql = "INSERT INTO users (name, email) VALUES (?, ?)";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, email);
            ps.executeUpdate();
            System.out.println("User added!");
        }
    }

    public static void viewUsers() throws SQLException {
        String sql = "SELECT * FROM users";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                System.out.println(rs.getInt("id") + ", " +
                                   rs.getString("name") + ", " +
                                   rs.getString("email"));
            }
        }
    }

    public static void updateUser(int id, String newName, String newEmail) throws SQLException {
        String sql = "UPDATE users SET name = ?, email = ? WHERE id = ?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, newName);
            ps.setString(2, newEmail);
            ps.setInt(3, id);
            ps.executeUpdate();
            System.out.println("User updated!");
        }
    }

    public static void deleteUser(int id) throws SQLException {
        String sql = "DELETE FROM users WHERE id = ?";
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("User deleted!");
        }
    }

    public static void main(String[] args) {
        try {
            addUser("Alice", "alice@example.com");
            viewUsers();
            updateUser(1, "Alice Updated", "alice.new@example.com");
            deleteUser(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
