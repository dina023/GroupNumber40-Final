// OWNER: Beksultan Sauytbek | ID: 220103118 | PATTERN: Decorator
public class InfectiousIsolationTagDecorator extends ClinicalReportLayer {

    public InfectiousIsolationTagDecorator(DiagnosticReportGenerator inner) {
        super(inner);
    }

    @Override
    protected DiagnosticReport enrich(DiagnosticReport draft, PatientEncounter encounter) {
        if (!encounter.isIsolationFlag()) {
            return draft;
        }
        return draft.withNote("BIOHAZARD: isolation room, full PPE, label all samples");
    }
}
