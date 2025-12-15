package ui;

import appointments.Appointment;
import appointments.AppointmentScheduler;
import records.BasicExaminationRecord;
import records.IExaminationRecord;
import records.decorators.SecurityLogDecorator;
import users.Doctor;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class DoctorDashboardGUI extends JFrame {

    private Doctor activeDoctor;
    private List<Appointment> myAppointments;
    private DefaultTableModel tableModel;
    private JTable table;

    public DoctorDashboardGUI(Doctor doctor) {
        this.activeDoctor = doctor;
        initializeUI();
        loadAppointmentsFromScheduler();
    }

    private void loadAppointmentsFromScheduler() {
        AppointmentScheduler scheduler = AppointmentScheduler.getInstance();
        String doktorIsmi = activeDoctor.getFullName();
        this.myAppointments = scheduler.getAppointmentsByDoctor(doktorIsmi);
        refreshTable();
    }

    private void initializeUI() {
        setTitle("Doktor Paneli - " + activeDoctor.getFullName());
        setSize(900, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(0, 102, 102));
        headerPanel.setBorder(new EmptyBorder(10, 20, 10, 20));

        JLabel lblTitle = new JLabel("Randevu Yönetim Ekranı (" + activeDoctor.getBranch() + ")");
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));

        JButton btnLogout = new JButton("Çıkış Yap");
        btnLogout.setBackground(Color.WHITE);
        btnLogout.setForeground(Color.RED);
        btnLogout.setFocusPainted(false);

        btnLogout.addActionListener(e -> {
            this.dispose(); // Doktor ekranını kapat
            new LoginGUI().setVisible(true); // Giriş ekranına dön
        });

        headerPanel.add(lblTitle, BorderLayout.WEST);
        headerPanel.add(btnLogout, BorderLayout.EAST);
        add(headerPanel, BorderLayout.NORTH);

        String[] columns = {"ID", "Tarih", "Saat", "Hasta Adı", "Durum"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 15));

        JButton btnComplete = new JButton("✅ Tamamla");
        JButton btnCancel = new JButton("🚫 İptal Et");
        JButton btnRecord = new JButton("📋 Kayıt/Ücret");
        JButton btnRefresh = new JButton("🔄 Listeyi Yenile");

        btnComplete.setBackground(new Color(40, 167, 69)); btnComplete.setForeground(Color.WHITE);
        btnCancel.setBackground(new Color(220, 53, 69)); btnCancel.setForeground(Color.WHITE);
        btnRecord.setBackground(new Color(23, 162, 184)); btnRecord.setForeground(Color.WHITE);
        btnRefresh.setBackground(Color.ORANGE);

        btnRefresh.addActionListener(e -> {
            loadAppointmentsFromScheduler();
            JOptionPane.showMessageDialog(this, "Liste güncellendi.");
        });

        btnComplete.addActionListener(e -> {
            Appointment app = getSelectedAppointment();
            if (app != null) {
                app.complete();
                refreshTable();
            }
        });

        btnCancel.addActionListener(e -> {
            Appointment app = getSelectedAppointment();
            if (app != null) {
                app.cancel();
                refreshTable();
            }
        });

        btnRecord.addActionListener(e -> {
            Appointment app = getSelectedAppointment();
            if (app != null) {
                if (app.getCurrentStatus().equals("Tamamlandı")) {
                    showRecordDetails(app);
                } else {
                    JOptionPane.showMessageDialog(this, "Önce muayeneyi tamamlamalısınız!");
                }
            }
        });

        buttonPanel.add(btnComplete);
        buttonPanel.add(btnCancel);
        buttonPanel.add(btnRecord);
        buttonPanel.add(btnRefresh);

        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        if (myAppointments != null) {
            for (Appointment app : myAppointments) {
                tableModel.addRow(new Object[]{
                        app.getAppointmentId(),
                        app.getDate(),
                        app.getTimeSlot(),
                        app.getPatientName(),
                        app.getCurrentStatus()
                });
            }
        }
    }

    private Appointment getSelectedAppointment() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Lütfen bir randevu seçiniz.");
            return null;
        }
        int id = (int) tableModel.getValueAt(selectedRow, 0);
        for(Appointment a : myAppointments) {
            if(a.getAppointmentId() == id) return a;
        }
        return null;
    }

    private void showRecordDetails(Appointment app) {
        IExaminationRecord record = new BasicExaminationRecord(app.getAppointmentId(), "Genel Muayene");
        IExaminationRecord decoratedRecord = new SecurityLogDecorator(record);

        String msg = "FATURA DETAYI:\n" +
                decoratedRecord.getRecordDetails() + "\n\n" +
                "Toplam Tutar: " + decoratedRecord.getCost() + " TL";
        JOptionPane.showMessageDialog(this, msg);
    }
}