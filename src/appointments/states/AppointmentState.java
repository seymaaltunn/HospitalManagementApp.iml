package appointments.states;

import appointments.Appointment;

public interface AppointmentState {

    String getStatusName();

    void cancel(Appointment appointment);

    void complete(Appointment appointment);

    void markNoShow(Appointment appointment); // <-- BU METODU EKLEYİN
}