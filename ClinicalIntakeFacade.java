// OWNER: Beksultan Sauytbek | ID: 220103118 | PATTERN: Facade
import java.util.HashMap;
import java.util.Map;

public class ClinicalIntakeFacade {
    private final Map<String, ClinicalRecordReader<String>> feeds = new HashMap<>();
    private final Map<String, ClinicalAcuityProtocol> wardProtocols = new HashMap<>();
    private final DiagnosticReportGenerator physicianView;
    private final DiagnosticReportGenerator researcherView;

    // i did this with ai SauytbekBeksultan
    public ClinicalIntakeFacade() {
        DiagnosticReportGenerator clinical = new InfectiousIsolationTagDecorator(
                new CriticalLabPagerDecorator(new BaseDiagnosticReport()));
        this.physicianView = clinical;
        this.researcherView = new HipaaSafeHarborRedactor(clinical);
    }

    public void registerFeed(String format, ClinicalRecordReader<String> reader) {
        feeds.put(format, reader);
    }

    public void assignWardProtocol(String ward, ClinicalAcuityProtocol rule) {
        wardProtocols.put(ward, rule);
    }

    public String intakeForPhysician(String format, String ward, String rawRecord) {
        return intake(format, ward, rawRecord, physicianView, true);
    }

    public String intakeForResearcher(String format, String ward, String rawRecord) {
        return intake(format, ward, rawRecord, researcherView, false);
    }

    // i did this with ai SauytbekBeksultan
    private String intake(String format, String ward, String rawRecord,
                          DiagnosticReportGenerator view, boolean showErrorDetail) {
        if (rawRecord == null || rawRecord.isBlank()) {
            return "INTAKE REJECTED: empty record\n";
        }
        ClinicalRecordReader<String> reader = feeds.get(format);
        if (reader == null) {
            return "INTAKE REJECTED: unknown feed format " + format + "\n";
        }
        ClinicalAcuityProtocol rule = wardProtocols.get(ward);
        if (rule == null) {
            return "INTAKE REJECTED: no scoring protocol for ward " + ward + "\n";
        }
        try {
            PatientEncounter encounter = reader.readRecord(rawRecord);
            return view.compose(encounter, rule.calculateAcuityRisk(encounter)).render();
        } catch (IllegalArgumentException error) {
            String reason = showErrorDetail ? error.getMessage() : "record failed validation";
            return "INTAKE REJECTED: " + reason + "\n";
        }
    }
}
