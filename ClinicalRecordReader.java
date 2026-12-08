// OWNER: MEMBER1_FULL_NAME | ID: 230103256 | PATTERN: Adapter
public interface ClinicalRecordReader<T> {
    PatientEncounter readRecord(T source);
}
