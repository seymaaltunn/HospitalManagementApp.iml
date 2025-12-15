package appointments.states;

import appointments.Appointment;

public class NoShowState implements AppointmentState {

    @Override
    public String getStatusName() {
        return "Gelmedi";
    }

    @Override
    public void cancel(Appointment context) {
        System.out.println("Hata: 'Gelmedi' olarak işaretlenmiş randevu iptal edilemez.");
    }

    @Override
    public void complete(Appointment context) {
        System.out.println("Hata: 'Gelmedi' olarak işaretlenmiş randevu tamamlanamaz.");
    }

    @Override
    public void markNoShow(Appointment context) {
        System.out.println("Hata: Randevu zaten 'Gelmedi' durumunda.");
    }
}