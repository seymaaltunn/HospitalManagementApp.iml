package records;

public class BasicExaminationRecord implements IExaminationRecord {

    private int appointmentId;
    private String diagnosisSummary;

    public BasicExaminationRecord(int appointmentId, String diagnosisSummary) {
        this.appointmentId = appointmentId;
        this.diagnosisSummary = diagnosisSummary;
    }

    @Override
    public String getRecordDetails() {
        return String.format("[Temel Kayıt #%d] Tanı Özeti: %s",
                appointmentId, diagnosisSummary);
    }

    @Override
    public double getCost() {
        return 50.0;
    }
}