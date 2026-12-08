// OWNER: Beksultan Sauytbek | ID: 220103118 | PATTERN: Decorator
import java.util.ArrayList;
import java.util.List;

public record DiagnosticReport(String patientId, String vitals, TriageAssessment assessment, List<String> notes) {

    // i did this with ai SauytbekBeksultan
    public DiagnosticReport {
        notes = List.copyOf(notes);
    }

    // i did this with ai SauytbekBeksultan
    public DiagnosticReport withNote(String note) {
        List<String> extended = new ArrayList<>(notes);
        extended.add(note);
        return new DiagnosticReport(patientId, vitals, assessment, extended);
    }

    // i did this with ai SauytbekBeksultan
    public DiagnosticReport withPatientId(String newId) {
        return new DiagnosticReport(newId, vitals, assessment, notes);
    }

    public String render() {
        StringBuilder text = new StringBuilder();
        text.append("Patient: ").append(patientId).append('\n');
        text.append("Vitals: ").append(vitals).append('\n');
        text.append("Protocol: ").append(assessment.getProtocolCode())
            .append(" | Score: ").append(assessment.getScore()).append('\n');
        text.append("Risk: ").append(assessment.getRiskLevel()).append('\n');
        text.append("Guidance: ").append(assessment.getClinicalGuidance()).append('\n');
        for (String note : notes) {
            text.append(" - ").append(note).append('\n');
        }
        return text.toString();
    }
}
