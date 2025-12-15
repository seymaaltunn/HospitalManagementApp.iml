package appointments.states;

import appointments.Appointment;

public class CancelledState implements AppointmentState {

    @Override
    public String getStatusName() {
        return "İptal Edildi";
    }

    @Override
    public void cancel(Appointment context) {
        System.out.println("Hata: Randevu zaten 'İptal Edildi' durumunda.");
    }

    @Override
    public void complete(Appointment context) {
        System.out.println("Hata: İptal edilmiş randevu tamamlanamaz.");
    }

    @Override
    public void markNoShow(Appointment context) {
        System.out.println("Hata: İptal edilmiş randevu 'Gelmedi' olarak işaretlenemez.");
    }
}