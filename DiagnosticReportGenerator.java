// OWNER: Beksultan Sauytbek | ID: 220103118 | PATTERN: Decorator
public interface DiagnosticReportGenerator {
    DiagnosticReport compose(PatientEncounter encounter, TriageAssessment assessment);
}
