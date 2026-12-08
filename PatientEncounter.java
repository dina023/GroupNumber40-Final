// OWNER: MEMBER1_FULL_NAME | ID: 230103256 | PATTERN: Adapter
public class PatientEncounter {

    private final String patientId;
    private final int heartRate;
    private final int systolicBP;
    private final int respiratoryRate;
    private final double lactateLevel;
    private final boolean isolationFlag;
    private final int ageYears;

    public PatientEncounter(String patientId,
                          int heartRate,
                          int systolicBP,
                          int respiratoryRate,
                          double lactateLevel,
                          boolean isolationFlag,
                          int ageYears) {

        if (patientId == null || patientId.trim().isEmpty()) {
            throw new IllegalArgumentException("Patient ID is missing");
        }
        if (heartRate <= 0 || systolicBP <= 0 || respiratoryRate <= 0
                || lactateLevel < 0
                || Double.isNaN(lactateLevel)
                || Double.isInfinite(lactateLevel)) {
            throw new IllegalArgumentException("Invalid patient measurements");
        }

        if (ageYears < 0 || ageYears > 130) {
            throw new IllegalArgumentException("Invalid patient age");
        }

        this.patientId = patientId.trim();
        this.heartRate = heartRate;
        this.systolicBP = systolicBP;
        this.respiratoryRate = respiratoryRate;
        this.lactateLevel = lactateLevel;
        this.isolationFlag = isolationFlag;
        this.ageYears = ageYears;
    }

    public String getPatientId() {
        return patientId;
    }

    public int getHeartRate() {
        return heartRate;
    }

    public int getSystolicBp() {
        return systolicBP;
    }

    public int getRespiratoryRate() {
        return respiratoryRate;
    }

    public double getLactateLevel() {
        return lactateLevel;
    }

    public boolean isIsolationFlag() {
        return isolationFlag;
    }

    public int getAgeYears() {
        return ageYears;
    }

    @Override
    public String toString() {
        return "PatientEncounter {" +
                "patientId='" + patientId + '\'' +
                ", heartRate=" + heartRate +
                ", systolicBP=" + systolicBP +
                ", respiratoryRate=" + respiratoryRate +
                ", lactateLevel=" + lactateLevel +
                ", isolationFlag=" + isolationFlag +
                ", ageYears=" + ageYears +
                '}';
    }
}
