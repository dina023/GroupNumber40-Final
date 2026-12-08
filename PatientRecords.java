public class PatientRecords {

    private final String patientId;
    private final int heartRate;
    private final int systolicBP;
    private final int respiratoryRate;
    private final double lactateLevel;
    private final boolean isolationFlag;

    public PatientRecords(String patientId,
                          int heartRate,
                          int systolicBP,
                          int respiratoryRate,
                          double lactateLevel,
                          boolean isolationFlag) {

        if (patientId == null || patientId.trim().isEmpty()) {
            throw new IllegalArgumentException("Patient ID is missing");
        }
        if (heartRate <= 0 || systolicBP <= 0 || respiratoryRate <= 0
                || lactateLevel < 0
                || Double.isNaN(lactateLevel)
                || Double.isInfinite(lactateLevel)) {
            throw new IllegalArgumentException("Invalid patient measurements");
        }

        this.patientId = patientId.trim();
        this.heartRate = heartRate;
        this.systolicBP = systolicBP;
        this.respiratoryRate = respiratoryRate;
        this.lactateLevel = lactateLevel;
        this.isolationFlag = isolationFlag;
    }

    public String getPatientId() {
        return patientId;
    }

    public int getHeartRate() {
        return heartRate;
    }

    public int getSystolicBP() {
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

    @Override
    public String toString() {
        return "PatientRecords {" +
                "patientId='" + patientId + '\'' +
                ", heartRate=" + heartRate +
                ", systolicBP=" + systolicBP +
                ", respiratoryRate=" + respiratoryRate +
                ", lactateLevel=" + lactateLevel +
                ", isolationFlag=" + isolationFlag +
                '}';
    }
}
