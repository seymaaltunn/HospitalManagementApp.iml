package appointments;

import appointments.observers.*;
import java.util.ArrayList;
import java.util.List;

public class AppointmentScheduler {

    private static AppointmentScheduler instance;
    private List<AppointmentObserver> observers;
    private List<Appointment> allAppointments;

    private AppointmentScheduler() {
        observers = new ArrayList<>();
        allAppointments = new ArrayList<>();
        observers.add(new DoctorNotifier());
        observers.add(new PatientNotifier());
    }

    public static synchronized AppointmentScheduler getInstance() {
        if (instance == null) {
            instance = new AppointmentScheduler();
        }
        return instance;
    }

    public void addAppointment(Appointment appointment) {
        allAppointments.add(appointment);
        System.out.println("Sistem: Yeni randevu eklendi. ID: " + appointment.getAppointmentId());
        notifyObservers(appointment, "YENİ_KAYIT");
    }

    public List<Appointment> getAppointmentsByDoctor(String doctorName) {
        List<Appointment> result = new ArrayList<>();
        for (Appointment app : allAppointments) {
            if (app.getDoctorName().contains(doctorName)) {
                result.add(app);
            }
        }
        return result;
    }

    public List<Appointment> getAppointmentsByPatient(String patientName) {
        List<Appointment> result = new ArrayList<>();
        for (Appointment app : allAppointments) {
            if (app.getPatientName().contains(patientName)) {
                result.add(app);
            }
        }
        return result;
    }

    public boolean isSlotAvailable(String doctorName, String date, String time) {
        for (Appointment app : allAppointments) {
            boolean matchDr = app.getDoctorName().equals(doctorName);
            boolean matchDate = app.getDate().equals(date);
            boolean matchTime = app.getTimeSlot().equals(time);

            boolean isActive = !app.getCurrentStatus().equals("İptal Edildi");

            if (matchDr && matchDate && matchTime && isActive) {
                return false;
            }
        }
        return true;
    }

    public void notifyObservers(Appointment appointment, String status) {
        for (AppointmentObserver observer : observers) {
            observer.update(appointment, status);
        }
    }
}