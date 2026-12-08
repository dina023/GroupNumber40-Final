public interface RecordTaker<T> {
    PatientRecords readRecord(T source);
}
