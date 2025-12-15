package appointments.states;

import appointments.Appointment;


public class CompletedState implements AppointmentState {

    @Override
    public String getStatusName() {
        return "Tamamlandı";
    }

    @Override
    public void cancel(Appointment context) {
        System.out.println("Hata: Tamamlanmış randevu iptal edilemez.");
    }

    @Override
    public void complete(Appointment context) {
        System.out.println("Hata: Randevu zaten 'Tamamlandı' durumunda.");
    }

    @Override
    public void markNoShow(Appointment context) {
        System.out.println("Hata: Tamamlanmış randevu 'Gelmedi' olarak işaretlenemez.");
    }
}