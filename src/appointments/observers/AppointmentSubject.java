package appointments.observers;

import appointments.Appointment;

public interface AppointmentSubject {


    void attach(AppointmentObserver observer);

    void detach(AppointmentObserver observer);

    void notifyObservers(Appointment appointment, String eventType);
}