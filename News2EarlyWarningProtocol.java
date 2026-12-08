// OWNER: Zhumatay Dina | ID: 240107023 | PATTERN: Strategy

/**
 * National Early Warning Score 2 (NEWS2) clinical scoring protocol.
 * Calculates an aggregate physiological risk score across respiratory rate,
 * systolic blood pressure, heart rate, and serum lactate levels.
 */
public class News2EarlyWarningProtocol implements ClinicalAcuityProtocol {

    @Override
    public String getProtocolCode() {
        return "NEWS2-ADULT-V2";
    }

    @Override
    public String getTargetWardType() {
        return "General Adult Inpatient / Emergency Ward";
    }

    @Override
    public TriageAssessment calculateAcuityRisk(PatientEncounter encounter) {
        if (encounter == null) {
            throw new IllegalArgumentException("PatientEncounter cannot be null for NEWS2 evaluation.");
        }

        int aggregateScore = 0;
        boolean hasSingleParameterRedFlag = false;

        // 1. Score Respiratory Rate (breaths per minute)
        int rr = encounter.getRespiratoryRate();
        int rrPoints = 0;
        if (rr <= 8 || rr >= 25) {
            rrPoints = 3;
        } else if (rr >= 21) {
            rrPoints = 2;
        } else if (rr >= 9 && rr <= 11) {
            rrPoints = 1;
        }
        if (rrPoints == 3) {
            hasSingleParameterRedFlag = true;
        }
        aggregateScore += rrPoints;

        // 2. Score Systolic Blood Pressure (mmHg)
        int sbp = encounter.getSystolicBp();
        int sbpPoints = 0;
        if (sbp <= 90 || sbp >= 220) {
            sbpPoints = 3;
        } else if (sbp <= 100) {
            sbpPoints = 2;
        } else if (sbp <= 110) {
            sbpPoints = 1;
        }
        if (sbpPoints == 3) {
            hasSingleParameterRedFlag = true;
        }
        aggregateScore += sbpPoints;

        // 3. Score Heart Rate (beats per minute)
        int hr = encounter.getHeartRate();
        int hrPoints = 0;
        if (hr <= 40 || hr >= 131) {
            hrPoints = 3;
        } else if (hr >= 111) {
            hrPoints = 2;
        } else if (hr <= 50 || hr >= 91) {
            hrPoints = 1;
        }
        if (hrPoints == 3) {
            hasSingleParameterRedFlag = true;
        }
        aggregateScore += hrPoints;

        // 4. Add metabolic stress points for elevated serum lactate (> 2.0 mmol/L)
        if (encounter.getLactateLevel() > 2.0) {
            aggregateScore += 2;
        }

        // Determine clinical risk tier and escalation trigger
        String riskLevel;
        boolean criticalEscalationRequired;
        String clinicalGuidance;

        if (aggregateScore >= 7) {
            riskLevel = "HIGH CLINICAL RISK";
            criticalEscalationRequired = true;
            clinicalGuidance = "Immediate ICU / Rapid Response Team assessment required.";
        } else if (aggregateScore >= 5 || hasSingleParameterRedFlag) {
            riskLevel = "MEDIUM-HIGH CLINICAL RISK";
            criticalEscalationRequired = true;
            clinicalGuidance = "Urgent physician review within 15 minutes; continuous monitoring.";
        } else if (aggregateScore >= 1) {
            riskLevel = "LOW CLINICAL RISK";
            criticalEscalationRequired = false;
            clinicalGuidance = "Routine ward nurse observation every 4 hours.";
        } else {
            riskLevel = "BASELINE STABLE";
            criticalEscalationRequired = false;
            clinicalGuidance = "Standard vital sign monitoring schedule.";
        }

        return new TriageAssessment(
            encounter,
            getProtocolCode(),
            aggregateScore,
            riskLevel,
            criticalEscalationRequired,
            clinicalGuidance
        );
    }
}
