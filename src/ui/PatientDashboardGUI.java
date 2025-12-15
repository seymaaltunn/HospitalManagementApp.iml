package ui;

import appointments.Appointment;
import appointments.AppointmentScheduler;
import users.Doctor;
import users.Patient;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Random;

public class PatientDashboardGUI extends JFrame {

    private Patient activePatient;

    private JComboBox<String> cmbTarih;
    private JComboBox<String> cmbBrans;
    private JComboBox<Doctor> cmbDoktor;
    private JPanel pnlSaatler;
    private JButton btnOnayla;
    private String selectedTime = null;

    private JTable tblRandevularim;
    private DefaultTableModel modelRandevularim;

    public PatientDashboardGUI(Patient patient) {
        this.activePatient = patient;
        setTitle("Hasta Paneli - " + activePatient.getFullName());
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
    }

    private void initComponents() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(60, 141, 188));
        headerPanel.setBorder(new EmptyBorder(10, 20, 10, 20));

        JLabel lblWelcome = new JLabel("Hoşgeldiniz, " + activePatient.getFullName());
        lblWelcome.setForeground(Color.WHITE);
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 16));

        JButton btnLogout = new JButton("Güvenli Çıkış");
        btnLogout.setBackground(Color.WHITE);
        btnLogout.setForeground(Color.RED);
        btnLogout.addActionListener(e -> {
            this.dispose();
            new LoginGUI().setVisible(true);
        });

        headerPanel.add(lblWelcome, BorderLayout.WEST);
        headerPanel.add(btnLogout, BorderLayout.EAST);
        add(headerPanel, BorderLayout.NORTH);

        JTabbedPane tabbedPane = new JTabbedPane();

        JPanel pnlRandevuAl = createBookingPanel();
        tabbedPane.addTab("📅 Yeni Randevu Al", pnlRandevuAl);

        JPanel pnlRandevularim = createMyAppointmentsPanel();
        tabbedPane.addTab("📋 Randevularım", pnlRandevularim);

        tabbedPane.addChangeListener(e -> {
            if (tabbedPane.getSelectedIndex() == 1) { // Randevularım sekmesi
                refreshMyTable();
            }
        });

        add(tabbedPane, BorderLayout.CENTER);
    }

    private JPanel createBookingPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setPreferredSize(new Dimension(300, 0));
        leftPanel.setBorder(new EmptyBorder(20, 20, 20, 20));

        leftPanel.add(new JLabel("📅 Tarih:"));
        cmbTarih = new JComboBox<>();
        LocalDate bugun = LocalDate.now();
        for (int i = 0; i < 7; i++) cmbTarih.addItem(bugun.plusDays(i).format(DateTimeFormatter.ofPattern("dd.MM.yyyy")));
        leftPanel.add(cmbTarih);

        leftPanel.add(Box.createVerticalStrut(20));
        leftPanel.add(new JLabel("🏥 Branş:"));
        cmbBrans = new JComboBox<>(new String[]{"Seçiniz...", "Dahiliye", "Göz", "Kardiyoloji"});
        leftPanel.add(cmbBrans);

        leftPanel.add(Box.createVerticalStrut(20));
        leftPanel.add(new JLabel("👨‍⚕️ Doktor:"));
        cmbDoktor = new JComboBox<>();
        cmbDoktor.setEnabled(false);
        leftPanel.add(cmbDoktor);

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBorder(new EmptyBorder(20, 20, 20, 20));
        pnlSaatler = new JPanel(new GridLayout(0, 4, 10, 10));
        centerPanel.add(new JLabel("Müsait Saatler", SwingConstants.CENTER), BorderLayout.NORTH);
        centerPanel.add(new JScrollPane(pnlSaatler), BorderLayout.CENTER);

        btnOnayla = new JButton("Randevuyu Onayla");
        btnOnayla.setEnabled(false);
        btnOnayla.setBackground(new Color(34, 139, 34));
        btnOnayla.setForeground(Color.WHITE);
        JPanel bottomPanel = new JPanel();
        bottomPanel.add(btnOnayla);

        cmbBrans.addActionListener(e -> {
            String brans = (String) cmbBrans.getSelectedItem();
            cmbDoktor.removeAllItems();
            pnlSaatler.removeAll();
            if(brans != null && !brans.equals("Seçiniz...")) {
                if(brans.equals("Kardiyoloji")) cmbDoktor.addItem(new Doctor("dr1", "1234", "Dr. Ali Veli", "Kardiyoloji"));
                else if(brans.equals("Dahiliye")) cmbDoktor.addItem(new Doctor("dr2", "1234", "Dr. Ayşe Yılmaz", "Dahiliye"));
                else cmbDoktor.addItem(new Doctor("dr3", "1234", "Dr. Mehmet Öz", brans));
                cmbDoktor.setEnabled(true);
            }
        });

        cmbDoktor.addActionListener(e -> {
            if(cmbDoktor.getSelectedItem() != null) saatleriOlustur();
        });

        cmbTarih.addActionListener(e -> {
            if(cmbDoktor.getSelectedItem() != null) saatleriOlustur();
        });

        btnOnayla.addActionListener(e -> {
            Doctor secilenDr = (Doctor) cmbDoktor.getSelectedItem();
            String tarih = (String) cmbTarih.getSelectedItem();

            boolean musait = AppointmentScheduler.getInstance().isSlotAvailable(secilenDr.getFullName(), tarih, selectedTime);
            if(!musait) {
                JOptionPane.showMessageDialog(this, "Bu saat doldu!");
                saatleriOlustur(); return;
            }

            int rId = new Random().nextInt(1000) + 1000;
            Appointment app = new Appointment(rId, activePatient.getUserId(), 0, tarih, selectedTime, "Scheduled", secilenDr.getFullName(), "", activePatient.getFullName(), "");

            AppointmentScheduler.getInstance().addAppointment(app);
            JOptionPane.showMessageDialog(this, "Randevu Oluşturuldu!");

            saatleriOlustur();
            btnOnayla.setEnabled(false);
        });

        panel.add(leftPanel, BorderLayout.WEST);
        panel.add(centerPanel, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createMyAppointmentsPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));

        String[] cols = {"ID", "Tarih", "Saat", "Doktor", "Durum"};
        modelRandevularim = new DefaultTableModel(cols, 0);
        tblRandevularim = new JTable(modelRandevularim);
        panel.add(new JScrollPane(tblRandevularim), BorderLayout.CENTER);

        JPanel btnPanel = new JPanel();
        JButton btnIptal = new JButton("🚫 Seçili Randevuyu İptal Et");
        JButton btnYenile = new JButton("🔄 Yenile");

        btnIptal.setBackground(Color.RED); btnIptal.setForeground(Color.WHITE);
        btnYenile.setBackground(Color.ORANGE);

        btnYenile.addActionListener(e -> refreshMyTable());

        btnIptal.addActionListener(e -> {
            int selectedRow = tblRandevularim.getSelectedRow();
            if(selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Lütfen iptal edilecek randevuyu seçin.");
                return;
            }

            int id = (int) modelRandevularim.getValueAt(selectedRow, 0);
            String durum = (String) modelRandevularim.getValueAt(selectedRow, 4);

            if(durum.equals("İptal Edildi")) {
                JOptionPane.showMessageDialog(this, "Bu randevu zaten iptal edilmiş.");
                return;
            }

            AppointmentScheduler scheduler = AppointmentScheduler.getInstance();
            List<Appointment> list = scheduler.getAppointmentsByPatient(activePatient.getFullName());
            for(Appointment app : list) {
                if(app.getAppointmentId() == id) {
                    app.cancel();
                    break;
                }
            }
            JOptionPane.showMessageDialog(this, "Randevu iptal edildi.");
            refreshMyTable();
            saatleriOlustur();
        });

        btnPanel.add(btnIptal);
        btnPanel.add(btnYenile);
        panel.add(btnPanel, BorderLayout.SOUTH);

        return panel;
    }

    private void refreshMyTable() {
        modelRandevularim.setRowCount(0);
        List<Appointment> list = AppointmentScheduler.getInstance().getAppointmentsByPatient(activePatient.getFullName());
        for(Appointment app : list) {
            modelRandevularim.addRow(new Object[]{
                    app.getAppointmentId(),
                    app.getDate(),
                    app.getTimeSlot(),
                    app.getDoctorName(),
                    app.getCurrentStatus()
            });
        }
    }

    private void saatleriOlustur() {
        pnlSaatler.removeAll();
        btnOnayla.setEnabled(false);

        if(cmbDoktor.getSelectedItem() == null) return;
        Doctor dr = (Doctor) cmbDoktor.getSelectedItem();
        String tarih = (String) cmbTarih.getSelectedItem();

        AppointmentScheduler scheduler = AppointmentScheduler.getInstance();

        for (int i = 9; i < 17; i++) {
            String saat = i + ":00";
            JButton btn = new JButton(saat);
            boolean isAvailable = scheduler.isSlotAvailable(dr.getFullName(), tarih, saat);

            if (isAvailable) {
                btn.setBackground(Color.WHITE);
                btn.addActionListener(ev -> {
                    for (Component c : pnlSaatler.getComponents()) c.setBackground(Color.WHITE);
                    btn.setBackground(Color.CYAN);
                    selectedTime = saat;
                    btnOnayla.setEnabled(true);
                });
            } else {
                btn.setBackground(new Color(255, 200, 200));
                btn.setEnabled(false);
                btn.setText(saat + " (Dolu)");
            }
            pnlSaatler.add(btn);
        }
        pnlSaatler.revalidate();
        pnlSaatler.repaint();
    }
}