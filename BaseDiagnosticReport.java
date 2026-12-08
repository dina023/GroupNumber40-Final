// OWNER: Beksultan Sauytbek | ID: 220103118 | PATTERN: Decorator
import java.util.List;

public class BaseDiagnosticReport implements DiagnosticReportGenerator {

    @Override
    public DiagnosticReport compose(PatientEncounter encounter, TriageAssessment assessment) {
        String vitals = "HR " + encounter.getHeartRate()
                + ", SBP " + encounter.getSystolicBp()
                + ", RR " + encounter.getRespiratoryRate()
                + ", Lactate " + encounter.getLactateLevel();
        return new DiagnosticReport(encounter.getPatientId(), vitals, assessment, List.of());
    }
}
