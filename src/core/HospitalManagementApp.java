package core;

import ui.LoginGUI;
import javax.swing.SwingUtilities;

public class HospitalManagementApp {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {

            DatabaseConnectionManager.getInstance();

            System.out.println("Sistem Başlatılıyor...");
            System.out.println("Veritabanı Bağlantısı Kontrol Ediliyor...");

            LoginGUI loginScreen = new LoginGUI();
            loginScreen.setVisible(true);
        });
    }
}