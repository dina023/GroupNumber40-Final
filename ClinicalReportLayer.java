// OWNER: Beksultan Sauytbek | ID: 220103118 | PATTERN: Decorator
// i did this with ai SauytbekBeksultan
public abstract class ClinicalReportLayer implements DiagnosticReportGenerator {
    private final DiagnosticReportGenerator inner;

    protected ClinicalReportLayer(DiagnosticReportGenerator inner) {
        this.inner = inner;
    }

    @Override
    public final DiagnosticReport compose(PatientEncounter encounter, TriageAssessment assessment) {
        return enrich(inner.compose(encounter, assessment), encounter);
    }

    protected abstract DiagnosticReport enrich(DiagnosticReport draft, PatientEncounter encounter);
}
