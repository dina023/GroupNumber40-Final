// OWNER: Beksultan Sauytbek | ID: 220103118 | PATTERN: Facade
public class Main {
    public static void main(String[] args) {
        ClinicalIntakeFacade intake = new ClinicalIntakeFacade();
        intake.registerFeed("HL7", new HL7Reader());
        intake.registerFeed("CSV", new CSVReader());
        intake.assignWardProtocol("ER", new News2EarlyWarningProtocol());
        intake.assignWardProtocol("ICU", new SepsisQsofaProtocol());

        String adultHl7 = String.join("\n",
                "PID|1||P-1001",
                "OBX|1|NM|HR||105",
                "OBX|2|NM|SYSBP||105",
                "OBX|3|NM|RR||21",
                "OBX|4|NM|LAC||1.4",
                "OBX|5|ST|ISO||NO",
                "OBX|6|NM|AGE||54");
        String septicCsv = "P-2002,131,84,29,4.6,YES,67";
        String childHl7 = String.join("\n",
                "PID|1||P-3003",
                "OBX|1|NM|HR||125",
                "OBX|2|NM|SYSBP||95",
                "OBX|3|NM|RR||28",
                "OBX|4|NM|LAC||1.9",
                "OBX|5|ST|ISO||YES",
                "OBX|6|NM|AGE||4");
        String brokenHl7 = "PID|1||P-4004\nOBX|1|NM|HR";

        System.out.println("=== SCENARIO 1: HL7, NEWS2, attending physician ===");
        System.out.println(intake.intakeForPhysician("HL7", "ER", adultHl7));

        System.out.println("=== SCENARIO 2: CSV, qSOFA, external researcher ===");
        System.out.println(intake.intakeForResearcher("CSV", "ICU", septicCsv));

        System.out.println("=== SCENARIO 3: ER switched to pediatric protocol at runtime ===");
        System.out.println("Before switch:");
        System.out.println(intake.intakeForPhysician("HL7", "ER", childHl7));
        intake.assignWardProtocol("ER", new PediatricAdjustedTriageProtocol());
        System.out.println("After switch:");
        System.out.println(intake.intakeForPhysician("HL7", "ER", childHl7));

        System.out.println("=== SCENARIO 4: malformed HL7 segment ===");
        System.out.println(intake.intakeForPhysician("HL7", "ER", brokenHl7));
    }
}
