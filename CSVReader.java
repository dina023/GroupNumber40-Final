// OWNER: MEMBER1_FULL_NAME | ID: 230103256 | PATTERN: Adapter
public class CSVReader implements ClinicalRecordReader<String> {


    @Override
    public PatientEncounter readRecord(String source) {
        if (source == null || source.trim().isEmpty()) {
            throw new IllegalArgumentException("CSV record is empty");
        }

        String[] fields = source.split(",", -1);
        if (fields.length != 7) {
            throw new IllegalArgumentException("CSV must contain exactly 7 fields");
        }

        try {
            String patientId = fields[0].trim();
            int heartRate = Integer.parseInt(fields[1].trim());
            int systolicBP = Integer.parseInt(fields[2].trim());
            int respiratoryRate = Integer.parseInt(fields[3].trim());
            double lactateLevel = Double.parseDouble(fields[4].trim());
            boolean isolationFlag = parseIsolation(fields[5].trim());
            int ageYears = Integer.parseInt(fields[6].trim());

            return new PatientEncounter(patientId, heartRate, systolicBP,
                    respiratoryRate, lactateLevel, isolationFlag, ageYears);

        } catch (NumberFormatException error) {
            throw new IllegalArgumentException("Invalid numeric value in CSV record");
        }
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
