// OWNER: Zhumatay Dina | ID: 240107023 | PATTERN: Strategy

/**
 * Quick Sequential Organ Failure Assessment (qSOFA) screening protocol.
 * Evaluates rapid sepsis and organ-dysfunction risk using respiratory rate,
 * systolic blood pressure, and hyperlactatemia thresholds.
 */
public class SepsisQsofaProtocol implements ClinicalAcuityProtocol {

    private static final int QSOFA_RESPIRATORY_THRESHOLD = 22;
    private static final int QSOFA_SBP_THRESHOLD = 100;
    private static final double SEPSIS_LACTATE_THRESHOLD = 2.0;

    @Override
    public String getProtocolCode() {
        return "QSOFA-SEPSIS-SCREEN";
    }

    @Override
    public String getTargetWardType() {
        return "Infectious Disease / Critical Sepsis Unit";
    }

    @Override
    public TriageAssessment calculateAcuityRisk(PatientEncounter encounter) {
        if (encounter == null) {
            throw new IllegalArgumentException("PatientEncounter cannot be null for qSOFA screening.");
        }

        int qsofaScore = 0;

        // Criterion 1: Tachypnea (respiratory rate >= 22 breaths/min)
        if (encounter.getRespiratoryRate() >= QSOFA_RESPIRATORY_THRESHOLD) {
            qsofaScore++;
        }

        // Criterion 2: Hypotension (systolic BP <= 100 mmHg)
        if (encounter.getSystolicBp() <= QSOFA_SBP_THRESHOLD) {
            qsofaScore++;
        }

        // Criterion 3: Tissue hypoperfusion indicated by serum lactate > 2.0 mmol/L
        if (encounter.getLactateLevel() > SEPSIS_LACTATE_THRESHOLD) {
            qsofaScore++;
        }

        // Classify sepsis risk and determine ICU escalation requirement
        String riskLevel;
        boolean criticalEscalationRequired;
        String clinicalGuidance;

        if (qsofaScore >= 2) {
            riskLevel = "CRITICAL SEPSIS ALERT";
            criticalEscalationRequired = true;
            clinicalGuidance = "Initiate Sepsis-6 bundle immediately: blood cultures, IV broad-spectrum antibiotics, fluid resuscitation.";
        } else if (qsofaScore == 1) {
            riskLevel = "MODERATE SEPSIS WATCH";
            criticalEscalationRequired = false;
            clinicalGuidance = "Repeat serum lactate in 2 hours and monitor organ perfusion.";
        } else {
            riskLevel = "LOW SEPSIS PROBABILITY";
            criticalEscalationRequired = false;
            clinicalGuidance = "No immediate organ dysfunction signs; continue standard care.";
        }

        return new TriageAssessment(
            encounter,
            getProtocolCode(),
            qsofaScore,
            riskLevel,
            criticalEscalationRequired,
            clinicalGuidance
        );
    }
}
