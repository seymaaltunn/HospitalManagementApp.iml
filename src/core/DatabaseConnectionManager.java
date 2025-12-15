package core;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnectionManager {

    private static DatabaseConnectionManager instance;
    private Connection connection;

    private static final String DB_URL = "jdbc:h2:mem:hospital_db;DB_CLOSE_DELAY=-1";
    private static final String DB_USER = "sa";
    private static final String DB_PASSWORD = "";

    private DatabaseConnectionManager() {
        try {
            this.connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            System.out.println("Veritabanı bağlantısı başarıyla kuruldu (Singleton).");
            initializeDatabase();
        } catch (SQLException e) {
            System.err.println("Veritabanı bağlantısı kurulurken hata: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static DatabaseConnectionManager getInstance() {
        if (instance == null) {
            synchronized (DatabaseConnectionManager.class) {
                if (instance == null) {
                    instance = new DatabaseConnectionManager();
                }
            }
        }
        return instance;
    }

    public Connection getConnection() {
        return this.connection;
    }

    private void initializeDatabase() throws SQLException {
        try (var stmt = connection.createStatement()) {

            stmt.execute("CREATE TABLE IF NOT EXISTS \"User\" (" +
                    "user_id INT PRIMARY KEY AUTO_INCREMENT, " +
                    "username VARCHAR(50) UNIQUE NOT NULL, " +
                    "password_hash VARCHAR(255) NOT NULL, " +
                    "role VARCHAR(10) NOT NULL " +
                    ");");

            stmt.execute("CREATE TABLE IF NOT EXISTS Patient (" +
                    "patient_id INT PRIMARY KEY, " +
                    "name VARCHAR(100) NOT NULL, " +
                    "surname VARCHAR(100) NOT NULL, " +
                    "tc_kimlik_no VARCHAR(11) UNIQUE NOT NULL, " +
                    "phone_number VARCHAR(15), " +
                    "FOREIGN KEY (patient_id) REFERENCES \"User\"(user_id) " +
                    ");");

            stmt.execute("CREATE TABLE IF NOT EXISTS Doctor (" +
                    "doctor_id INT PRIMARY KEY, " +
                    "branch VARCHAR(100) NOT NULL, " +
                    "working_hours VARCHAR(255), " +
                    "FOREIGN KEY (doctor_id) REFERENCES \"User\"(user_id) " +
                    ");");

            stmt.execute("CREATE TABLE IF NOT EXISTS Appointment (" +
                    "appointment_id INT PRIMARY KEY AUTO_INCREMENT, " +
                    "patient_id INT NOT NULL, " +
                    "doctor_id INT NOT NULL, " +
                    "date DATE NOT NULL, " +
                    "time_slot VARCHAR(5) NOT NULL, " +
                    "status VARCHAR(50) NOT NULL, " +
                    "FOREIGN KEY (patient_id) REFERENCES Patient(patient_id), " +
                    "FOREIGN KEY (doctor_id) REFERENCES Doctor(doctor_id) " +
                    ");");
        }
    }
}