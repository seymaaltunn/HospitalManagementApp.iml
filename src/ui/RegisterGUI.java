package ui;

import core.DatabaseConnectionManager;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class RegisterGUI extends JFrame {

    private JTextField txtName = new JTextField(15);
    private JTextField txtSurname = new JTextField(15);
    private JTextField txtUsername = new JTextField(15);
    private JPasswordField txtPassword = new JPasswordField(15);
    private JButton btnRegister = new JButton("Kaydı Tamamla");

    public RegisterGUI() {
        setTitle("Hasta Kayıt Ekranı");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // Ana program kapanmasın
        setLayout(new GridBagLayout());

        initUI();
    }

    private void initUI() {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitle = new JLabel("Yeni Hasta Kaydı");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        add(lblTitle, gbc);

        addFormItem("Ad:", txtName, 1, gbc);
        addFormItem("Soyad:", txtSurname, 2, gbc);
        addFormItem("Kullanıcı Adı:", txtUsername, 3, gbc);
        addFormItem("Şifre:", txtPassword, 4, gbc);

        btnRegister.setBackground(new Color(40, 167, 69));
        btnRegister.setForeground(Color.WHITE);
        btnRegister.addActionListener(e -> registerUser());

        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        add(btnRegister, gbc);
    }

    private void addFormItem(String label, Component comp, int y, GridBagConstraints gbc) {
        gbc.gridwidth = 1;
        gbc.gridx = 0; gbc.gridy = y;
        add(new JLabel(label), gbc);
        gbc.gridx = 1;
        add(comp, gbc);
    }

    private void registerUser() {
        String name = txtName.getText();
        String surname = txtSurname.getText();
        String user = txtUsername.getText();
        String pass = new String(txtPassword.getText());

        if (name.isEmpty() || surname.isEmpty() || user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Lütfen tüm alanları doldurun!");
            return;
        }

        Connection conn = DatabaseConnectionManager.getInstance().getConnection();

        try {
            String sqlUser = "INSERT INTO \"User\" (username, password_hash, role) VALUES (?, ?, 'HASTA')";
            PreparedStatement psUser = conn.prepareStatement(sqlUser, Statement.RETURN_GENERATED_KEYS);
            psUser.setString(1, user);
            psUser.setString(2, pass);
            psUser.executeUpdate();

            ResultSet rs = psUser.getGeneratedKeys();
            int userId = 0;
            if (rs.next()) {
                userId = rs.getInt(1);
            }

            if (userId > 0) {
                String sqlPatient = "INSERT INTO Patient (patient_id, name, surname, tc_kimlik_no) VALUES (?, ?, ?, ?)";
                PreparedStatement psPatient = conn.prepareStatement(sqlPatient);
                psPatient.setInt(1, userId);
                psPatient.setString(2, name);
                psPatient.setString(3, surname);
                psPatient.setString(4, "111" + userId);
                psPatient.executeUpdate();

                JOptionPane.showMessageDialog(this, "Kayıt Başarılı! Şimdi giriş yapabilirsiniz.");
                this.dispose();
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Hata: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
}