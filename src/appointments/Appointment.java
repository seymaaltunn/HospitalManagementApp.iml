package appointments;

import appointments.states.*;

public class Appointment {

    private int appointmentId;
    private int patientId;
    private int doctorId;

    private String date;
    private String timeSlot;

    private String doctorName;
    private String doctorSurname;
    private String patientName;
    private String patientSurname;

    private AppointmentState currentState;
    private AppointmentScheduler scheduler;


    public Appointment(int appointmentId, int patientId, int doctorId,
                       String date, String timeSlot, String initialStatus,
                       String doctorName, String doctorSurname,
                       String patientName, String patientSurname)
    {
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.date = date;
        this.timeSlot = timeSlot;

        this.doctorName = doctorName;
        this.doctorSurname = doctorSurname;
        this.patientName = patientName;
        this.patientSurname = patientSurname;


        this.scheduler = AppointmentScheduler.getInstance();

        setInitialState(initialStatus);
    }

    private void setInitialState(String status) {
        if ("Cancelled".equalsIgnoreCase(status)) {
            this.currentState = new CancelledState();
        } else if ("Completed".equalsIgnoreCase(status)) {
            this.currentState = new CompletedState();
        } else if ("NoShow".equalsIgnoreCase(status)) {
            this.currentState = new NoShowState();
        } else {
            this.currentState = new ScheduledState(); // Varsayılan: Planlandı
        }
    }


    public void setState(AppointmentState newState) {
        System.out.println("Randevu ID " + appointmentId + " Durum Değişikliği: " +
                currentState.getStatusName() + " -> " + newState.getStatusName());

        this.currentState = newState;

        this.scheduler.notifyObservers(this, newState.getStatusName());
    }

    public void cancel() {
        currentState.cancel(this);
    }

    public void complete() {
        currentState.complete(this);
    }

    public void markNoShow() {
        currentState.markNoShow(this);
    }


    public int getAppointmentId() { return appointmentId; }

    public String getCurrentStatus() { return currentState.getStatusName(); }

    public String getDoctorName() { return doctorName; }

    public String getDoctorSurname() { return doctorSurname; }

    public String getDate() { return date; }

    public String getTimeSlot() { return timeSlot; }

    public String getPatientName() { return patientName; }

    public String getPatientSurname() { return patientSurname; }

    public int getPatientId() { return patientId; }

    public int getDoctorId() { return doctorId; }

    public String getAppointmentDetails() {
        return String.format("ID: %d | Durum: %s | Dr: %s %s | Tarih: %s %s",
                appointmentId, getCurrentStatus(), doctorName, doctorSurname, date, timeSlot);
    }
}