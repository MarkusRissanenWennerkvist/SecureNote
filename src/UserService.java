import java.util.ArrayList;


import java.sql.*;

public class UserService {

    public void register(User newUser) {
        if (userExists(newUser.getUsername())) {
            System.out.println("User already exists!");
            return;
        }

        String salt = PasswordHasher.generateSalt();
        String hashedPassword = PasswordHasher.hashPassword(newUser.getPassword(), salt);

        String sql = "INSERT INTO users (username, password_hash, salt, role) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, newUser.getUsername());
            stmt.setString(2, hashedPassword);
            stmt.setString(3, salt);
            stmt.setString(4, "USER"); // hårdkodat, bara USER kan registrera sig

            stmt.executeUpdate();
            System.out.println("User " + newUser.getUsername() + " has been successfully registered!");

        } catch (SQLException e) {
            System.out.println("Something went wrong during registration: " + e.getMessage());
        }
    }

    public boolean userExists(String username) {
        String sql = "SELECT id FROM users WHERE username = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();
            return rs.next(); // true om minst en rad hittades

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
            return false;
        }
    }

    public User login(String username, String password) {
        String sql = "SELECT id, password_hash, role, salt FROM users WHERE username = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String storedHash = rs.getString("password_hash");
                String salt = rs.getString("salt");
                String enteredHash = PasswordHasher.hashPassword(password, salt);

                if (enteredHash.equals(storedHash)) {
                    System.out.println("Welcome " + username);
                    User loggedInUser = new User(username, enteredHash);
                    loggedInUser.setId(rs.getInt("id"));
                    loggedInUser.setRole(rs.getString("role"));
                    return loggedInUser;
                } else {
                    System.out.println("Wrong password!");
                    return null;
                }
            } else {
                System.out.println("User not found!");
                return null;
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
            return null;
        }

    }
}
