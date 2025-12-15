package records;

public abstract class RecordDecorator implements IExaminationRecord {

    protected IExaminationRecord wrappedRecord;

    public RecordDecorator(IExaminationRecord record) {
        this.wrappedRecord = record;
    }

    @Override
    public String getRecordDetails() {
        return wrappedRecord.getRecordDetails();
    }

    @Override
    public double getCost() {
        return wrappedRecord.getCost();
    }
}