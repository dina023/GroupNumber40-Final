// OWNER: Beksultan Sauytbek | ID: 220103118 | PATTERN: Decorator
public class HipaaSafeHarborRedactor extends ClinicalReportLayer {
    private static final String MASK = "[REDACTED]";

    public HipaaSafeHarborRedactor(DiagnosticReportGenerator inner) {
        super(inner);
    }

    @Override
    protected DiagnosticReport enrich(DiagnosticReport draft, PatientEncounter encounter) {
        return draft.withPatientId(MASK)
                .withNote("HIPAA Safe Harbor: patient identifier removed for research use");
    }
}
