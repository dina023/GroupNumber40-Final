// OWNER: Zhumatay Dina | ID: 240107023 | PATTERN: Strategy

public class TriageAssessment {

    private final PatientEncounter encounter;
    private final String protocolCode;
    private final int score;
    private final String riskLevel;
    private final boolean criticalEscalationRequired;
    private final String clinicalGuidance;

    public TriageAssessment(PatientEncounter encounter,
                            String protocolCode,
                            int score,
                            String riskLevel,
                            boolean criticalEscalationRequired,
                            String clinicalGuidance) {
        this.encounter = encounter;
        this.protocolCode = protocolCode;
        this.score = score;
        this.riskLevel = riskLevel;
        this.criticalEscalationRequired = criticalEscalationRequired;
        this.clinicalGuidance = clinicalGuidance;
    }

    public PatientEncounter getEncounter() {
        return encounter;
    }

    public String getProtocolCode() {
        return protocolCode;
    }

    public int getScore() {
        return score;
    }

    public String getRiskLevel() {
        return riskLevel;
    }

    public boolean isCriticalEscalationRequired() {
        return criticalEscalationRequired;
    }

    public String getClinicalGuidance() {
        return clinicalGuidance;
    }
}
