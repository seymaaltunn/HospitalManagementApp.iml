package appointments.observers;

import appointments.Appointment;

public class PatientNotifier implements AppointmentObserver {

    @Override
    public void update(Appointment appointment, String eventType) {
        if (eventType.equals("IPTAL")) {
            System.out.println("-> [HASTA BİLDİRİM]: Randevu #" + appointment.getAppointmentId() + " iptal işleminiz başarıyla alındı.");
        } else if (eventType.equals("GUNCELLEME")) {
            System.out.println("-> [HASTA BİLDİRİM]: Randevu #" + appointment.getAppointmentId() + " güncellendi. Yeni durum: " + appointment.getCurrentStatus());
        }
    }
}