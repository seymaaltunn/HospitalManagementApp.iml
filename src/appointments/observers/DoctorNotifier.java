package appointments.observers;

import appointments.Appointment;

public class DoctorNotifier implements AppointmentObserver {

    @Override
    public void update(Appointment appointment, String eventType) {
        if (eventType.equals("IPTAL")) {
            System.out.println("-> [DOKTOR BİLDİRİM]: Randevu #" + appointment.getAppointmentId() + " İPTAL EDİLDİ. Randevu saati (" + appointment.getTimeSlot() + ") artık müsait.");
        } else if (eventType.equals("TAMAMLANDI")) {
            System.out.println("-> [DOKTOR BİLDİRİM]: Randevu #" + appointment.getAppointmentId() + " (Hasta: " + appointment.getPatientId() + ") muayenesi başarıyla tamamlandı.");
        }
    }
}