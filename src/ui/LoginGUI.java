package ui;

import core.DatabaseConnectionManager;
import users.AbstractUser;
import users.Doctor;
import users.Patient;
import users.UserFactory;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.Connection;

public class LoginGUI extends JFrame {

    private final JTextField usernameField = new JTextField(15);
    private final JPasswordField passwordField = new JPasswordField(15);
    private final JButton loginButton = new JButton("Giriş Yap");
    private final JButton registerButton = new JButton("Kayıt Ol"); // YENİ BUTON
    private final JLabel statusLabel = new JLabel("Lütfen bilgilerinizi giriniz.");

    public LoginGUI() {
        super("Hastane Randevu Sistemi - Giriş");
        initializeUI();
        setupListeners();
    }

    private void initializeUI() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel = new JLabel("Hoşgeldiniz");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 22));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        titleLabel.setForeground(new Color(0, 102, 102));

        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        add(titleLabel, gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = 1;
        add(new JLabel("Kullanıcı Adı:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1;
        add(usernameField, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        add(new JLabel("Şifre:"), gbc);
        gbc.gridx = 1; gbc.gridy = 2;
        add(passwordField, gbc);

        JPanel btnPanel = new JPanel(new GridLayout(1, 2, 10, 0));

        loginButton.setBackground(new Color(0, 102, 102));
        loginButton.setForeground(Color.WHITE);

        registerButton.setBackground(new Color(23, 162, 184));
        registerButton.setForeground(Color.WHITE);

        btnPanel.add(loginButton);
        btnPanel.add(registerButton);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        add(btnPanel, gbc);

        statusLabel.setForeground(Color.GRAY);
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        add(statusLabel, gbc);

        setSize(450, 350);
        setLocationRelativeTo(null);
    }

    private void setupListeners() {
        loginButton.addActionListener(this::handleLogin);

        registerButton.addActionListener(e -> {
            new RegisterGUI().setVisible(true);
        });
    }

    private void handleLogin(ActionEvent e) {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        Connection dbConnection = DatabaseConnectionManager.getInstance().getConnection();

        AbstractUser user = UserFactory.createUser(username, password, dbConnection);

        if (user == null) {
            if (username.equals("doktor") && password.equals("1234")) {
                user = new Doctor("doktor", "1234", "Dr. Ali Veli", "Kardiyoloji");
            } else if (username.equals("hasta") && password.equals("1234")) {
                user = new Patient("hasta", "1234", "Ahmet Yılmaz");
            }
        }

        if (user != null) {
            statusLabel.setText("Giriş Başarılı!");
            dispose();
            openDashboard(user);
        } else {
            statusLabel.setText("Hatalı kullanıcı adı veya şifre.");
            statusLabel.setForeground(Color.RED);
        }
    }

    private void openDashboard(AbstractUser user) {
        if (user instanceof Patient) {
            new PatientDashboardGUI((Patient) user).setVisible(true);
        } else if (user instanceof Doctor) {
            new DoctorDashboardGUI((Doctor) user).setVisible(true);
        }
    }
}