package appointments.observers;

import appointments.Appointment;


public interface AppointmentObserver {


    void update(Appointment appointment, String eventType);
}