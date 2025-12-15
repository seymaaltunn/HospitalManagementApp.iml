package users;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserFactory {


    public static AbstractUser createUser(String username, String password, Connection connection) {
        String userSql = "SELECT user_id, role FROM \"User\" WHERE username = ? AND password_hash = ?";

        try (PreparedStatement userPs = connection.prepareStatement(userSql)) {
            userPs.setString(1, username);
            userPs.setString(2, password);

            try (ResultSet userRs = userPs.executeQuery()) {
                if (userRs.next()) {
                    int userId = userRs.getInt("user_id");
                    String role = userRs.getString("role");

                    return createSpecificUser(userId, username, role, connection);
                }
            }
        } catch (SQLException e) {
            System.err.println("Giriş Hatası: " + e.getMessage());
            e.printStackTrace();
        }

        return null;
    }


    private static AbstractUser createSpecificUser(int userId, String username, String role, Connection connection) throws SQLException {

        if ("HASTA".equalsIgnoreCase(role) || "patient".equalsIgnoreCase(role)) {
            String sql = "SELECT name, surname, phone_number FROM Patient WHERE patient_id = ?";

            try (PreparedStatement ps = connection.prepareStatement(sql)) {
                ps.setInt(1, userId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return new Patient(
                                userId,
                                rs.getString("name"),
                                rs.getString("surname"),
                                username,
                                rs.getString("phone_number")
                        );
                    }
                }
            }

        } else if ("DOKTOR".equalsIgnoreCase(role) || "doctor".equalsIgnoreCase(role)) {
            String sql = "SELECT name, surname, phone_number, branch, working_hours FROM Doctor WHERE doctor_id = ?";

            try (PreparedStatement ps = connection.prepareStatement(sql)) {
                ps.setInt(1, userId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        return new Doctor(
                                userId,
                                rs.getString("name"),
                                rs.getString("surname"),
                                username,
                                rs.getString("phone_number"),
                                rs.getString("branch"),
                                rs.getString("working_hours")
                        );
                    }
                }
            }
        }

        return null;
    }
}