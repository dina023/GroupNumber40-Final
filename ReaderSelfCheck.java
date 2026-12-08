// OWNER: MEMBER1_FULL_NAME | ID: 230103256 | PATTERN: Adapter
public class ReaderSelfCheck {

    public static void main(String[] args) {
        System.out.println("================================");
        System.out.println("CLINICAL INTAKE - MEMBER 1");
        System.out.println("================================");

        // Scenario 1: Read a valid HL7 message.
        System.out.println("\nSCENARIO 1: HL7 INPUT");

        String hl7Message =
                "PID|1||P-101\n" +
                "OBX|1|NM|HR||118\n" +
                "OBX|2|NM|SYSBP||90\n" +
                "OBX|3|NM|RR||24\n" +
                "OBX|4|NM|LAC||3.5\n" +
                "OBX|5|ST|ISO||YES\n" +
                "OBX|6|NM|AGE||45";

        ClinicalRecordReader<String> hl7Reader = new HL7Reader();

        try {
            PatientEncounter hl7Patient = hl7Reader.readRecord(hl7Message);
            System.out.println("HL7 successfully processed:");
            System.out.println(hl7Patient);
        } catch (IllegalArgumentException error) {
            System.out.println("HL7 ERROR: " + error.getMessage());
        }

        // Scenario 2: Read a valid CSV record.
        System.out.println("\nSCENARIO 2: CSV INPUT");

        String csvLine = "P-202,105,110,20,2.1,NO,33";
        ClinicalRecordReader<String> csvReader = new CSVReader();

        try {
            PatientEncounter csvPatient = csvReader.readRecord(csvLine);
            System.out.println("CSV successfully processed:");
            System.out.println(csvPatient);
        } catch (IllegalArgumentException error) {
            System.out.println("CSV ERROR: " + error.getMessage());
        }

        // Scenario 3: Reject a malformed HL7 observation segment.
        System.out.println("\nSCENARIO 3: MALFORMED HL7");

        String malformedMessage =
                "PID|1||P-303\n" +
                "OBX|1|NM|HR\n" +
                "OBX|2|NM|SYSBP||90\n" +
                "OBX|3|NM|RR||24\n" +
                "OBX|4|NM|LAC||3.5\n" +
                "OBX|5|ST|ISO||YES\n" +
                "OBX|6|NM|AGE||45";

        try {
            hl7Reader.readRecord(malformedMessage);
            System.out.println("Unexpected success");
        } catch (IllegalArgumentException error) {
            System.out.println("Malformed HL7 correctly rejected: "
                    + error.getMessage());
        }

        System.out.println("\n================================");
        System.out.println("TESTING COMPLETED");
        System.out.println("================================");
    }
}
