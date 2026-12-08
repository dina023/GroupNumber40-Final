// OWNER: Zhumatay Dina | ID: 240107023 | PATTERN: Strategy

/**
 * Pediatric Age-Adjusted Triage Protocol.
 * Applies physiological vital-sign thresholds stratified by pediatric age brackets:
 * Infant (<2 years), Child (2-12 years), and Adolescent (13+ years).
 */
public class PediatricAdjustedTriageProtocol implements ClinicalAcuityProtocol {

    @Override
    public String getProtocolCode() {
        return "PEWS-AGE-ADJUSTED";
    }

    @Override
    public String getTargetWardType() {
        return "Pediatric Emergency & Neonatal Ward";
    }

    @Override
    public TriageAssessment calculateAcuityRisk(PatientEncounter encounter) {
        if (encounter == null) {
            throw new IllegalArgumentException("PatientEncounter cannot be null for Pediatric triage.");
        }

        int age = encounter.getAgeYears();
        int hr = encounter.getHeartRate();
        int rr = encounter.getRespiratoryRate();
        int sbp = encounter.getSystolicBp();
        double lactate = encounter.getLactateLevel();

        int pediatricRiskPoints = 0;
        String ageBracket;

        // Evaluate age-bracketed vital thresholds
        if (age < 2) {
            ageBracket = "Infant (<2 yrs)";
            if (hr > 160 || hr < 90) {
                pediatricRiskPoints += 3;
            }
            if (rr > 50 || rr < 25) {
                pediatricRiskPoints += 3;
            }
            if (sbp < 70) {
                pediatricRiskPoints += 3;
            }
        } else if (age <= 12) {
            ageBracket = "Child (2-12 yrs)";
            if (hr > 130 || hr < 70) {
                pediatricRiskPoints += 3;
            }
            if (rr > 30 || rr < 18) {
                pediatricRiskPoints += 3;
            }
            if (sbp < 80) {
                pediatricRiskPoints += 3;
            }
        } else {
            ageBracket = "Adolescent (13+ yrs)";
            if (hr > 110 || hr < 55) {
                pediatricRiskPoints += 3;
            }
            if (rr > 22 || rr < 12) {
                pediatricRiskPoints += 3;
            }
            if (sbp < 90) {
                pediatricRiskPoints += 3;
            }
        }

        // Add points for elevated pediatric lactate (> 2.5 mmol/L)
        if (lactate > 2.5) {
            pediatricRiskPoints += 2;
        }

        // Determine pediatric escalation severity
        String riskLevel;
        boolean criticalEscalationRequired;
        String clinicalGuidance;

        if (pediatricRiskPoints >= 5) {
            riskLevel = "CRITICAL PEDIATRIC DETERIORATION [" + ageBracket + "]";
            criticalEscalationRequired = true;
            clinicalGuidance = "Immediate PICU (Pediatric ICU) activation and pediatric resuscitation team.";
        } else if (pediatricRiskPoints >= 3) {
            riskLevel = "URGENT PEDIATRIC REVIEW [" + ageBracket + "]";
            criticalEscalationRequired = true;
            clinicalGuidance = "Senior pediatrician bedside evaluation within 10 minutes.";
        } else {
            riskLevel = "STABLE PEDIATRIC BASELINE [" + ageBracket + "]";
            criticalEscalationRequired = false;
            clinicalGuidance = "Age-appropriate vitals within normal range; routine pediatric observation.";
        }

        return new TriageAssessment(
            encounter,
            getProtocolCode(),
            pediatricRiskPoints,
            riskLevel,
            criticalEscalationRequired,
            clinicalGuidance
        );
    }
}
