// OWNER: Beksultan Sauytbek | ID: 220103118 | PATTERN: Decorator
public class CriticalLabPagerDecorator extends ClinicalReportLayer {

    public CriticalLabPagerDecorator(DiagnosticReportGenerator inner) {
        super(inner);
    }

    @Override
    protected DiagnosticReport enrich(DiagnosticReport draft, PatientEncounter encounter) {
        TriageAssessment assessment = draft.assessment();
        if (!assessment.isCriticalEscalationRequired()) {
            return draft;
        }
        return draft.withNote("ICU PAGER: immediate escalation, " + assessment.getProtocolCode()
                + " score " + assessment.getScore());
    }
}
