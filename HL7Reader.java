// OWNER: MEMBER1_FULL_NAME | ID: 230103256 | PATTERN: Adapter
public class HL7Reader implements ClinicalRecordReader<String> {

    @Override
    public PatientEncounter readRecord(String source) {
        if (source == null || source.trim().isEmpty()) {
            throw new IllegalArgumentException("HL7 message is empty");
        }

        String patientId = null;
        int heartRate = 0;
        int systolicBP = 0;
        int respiratoryRate = 0;
        double lactateLevel = -1.0;
        boolean isolationFlag = false;
        int ageYears = 0;

        boolean hasHeartRate = false;
        boolean hasSystolicBP = false;
        boolean hasRespiratoryRate = false;
        boolean hasLactate = false;
        boolean hasIsolation = false;
        boolean hasAge = false;

        String[] segments = source.replace('\r', '\n').split("\n");

        for (String segment : segments) {
            if (segment.trim().isEmpty()) {
                continue;
            }

            String[] fields = segment.split("\\|", -1);

            if ("PID".equals(fields[0])) {
                if (fields.length < 4 || fields[3].trim().isEmpty()) {
                    throw new IllegalArgumentException("Malformed PID segment");
                }

                String foundId = fields[3].trim();
                if (patientId != null && !patientId.equals(foundId)) {
                    throw new IllegalArgumentException("Conflicting patient IDs");
                }
                patientId = foundId;

            } else if ("OBX".equals(fields[0])) {
                if (fields.length < 6
                        || fields[1].trim().isEmpty()
                        || fields[2].trim().isEmpty()
                        || fields[3].trim().isEmpty()
                        || fields[5].trim().isEmpty()) {
                    throw new IllegalArgumentException("Malformed OBX segment");
                }

                String observationCode = fields[3].split("\\^", 2)[0].trim();
                String value = fields[5].trim();

                try {
                    switch (observationCode) {
                        case "HR":
                            heartRate = Integer.parseInt(value);
                            hasHeartRate = true;
                            break;
                        case "SYSBP":
                            systolicBP = Integer.parseInt(value);
                            hasSystolicBP = true;
                            break;
                        case "RR":
                            respiratoryRate = Integer.parseInt(value);
                            hasRespiratoryRate = true;
                            break;
                        case "LAC":
                            lactateLevel = Double.parseDouble(value);
                            hasLactate = true;
                            break;
                        case "ISO":
                            isolationFlag = parseIsolation(value);
                            hasIsolation = true;
                            break;
                        case "AGE":
                            ageYears = Integer.parseInt(value);
                            hasAge = true;
                            break;
                        default:
                            // Other observation types are not used by this project.
                            break;
                    }
                } catch (NumberFormatException error) {
                    throw new IllegalArgumentException(
                            "Invalid numeric value in OBX: " + observationCode);
                }
            }
        }

        if (patientId == null) {
            throw new IllegalArgumentException("Patient ID not found in PID segment");
        }

        if (!hasHeartRate || !hasSystolicBP || !hasRespiratoryRate
                || !hasLactate || !hasIsolation || !hasAge) {
            throw new IllegalArgumentException("Incomplete patient observations");
        }

        return new PatientEncounter(patientId, heartRate, systolicBP,
                respiratoryRate, lactateLevel, isolationFlag, ageYears);
    }

    private boolean parseIsolation(String value) {
        if ("YES".equalsIgnoreCase(value)
                || "TRUE".equalsIgnoreCase(value)
                || "1".equals(value)) {
            return true;
        }
        if ("NO".equalsIgnoreCase(value)
                || "FALSE".equalsIgnoreCase(value)
                || "0".equals(value)) {
            return false;
        }
        throw new IllegalArgumentException("Invalid isolation value: " + value);
    }
}
