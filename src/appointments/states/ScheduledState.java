package appointments.states;

import appointments.Appointment;

public class ScheduledState implements AppointmentState {

    @Override
    public String getStatusName() {
        return "Planlanmış";
    }

    @Override
    public void cancel(Appointment context) {
        context.setState(new CancelledState());
        System.out.println("-> Durum Değişikliği: Randevu iptal edildi.");
    }

    @Override
    public void complete(Appointment context) {
        context.setState(new CompletedState());
        System.out.println("-> Durum Değişikliği: Randevu tamamlandı ve muayene yapıldı.");
    }

    @Override
    public void markNoShow(Appointment context) {
        context.setState(new NoShowState());
        System.out.println("-> Durum Değişikliği: Hasta randevuya gelmedi.");
    }
}