package records.decorators;

import records.IExaminationRecord;
import records.RecordDecorator;
import java.time.LocalDateTime;

public class SecurityLogDecorator extends RecordDecorator {

    public SecurityLogDecorator(IExaminationRecord record) {
        super(record);
    }

    @Override
    public String getRecordDetails() {
        String details = super.getRecordDetails();
        System.out.println("[GÜVENLİK LOG]: Kayıt " + LocalDateTime.now() + " tarihinde görüntülendi.");
        return details + " (Durum: Güvenlik Kontrolü Geçti)";
    }

    @Override
    public double getCost() {
        return super.getCost() + 5.0;
    }
}