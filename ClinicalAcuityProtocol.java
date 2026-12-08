// OWNER: Zhumatay Dina | ID: 240107023 | PATTERN: Strategy

/**
 * Defines a clinical triage scoring protocol for evaluating acute patient deterioration.
 * Implementations can be swapped dynamically per hospital ward at runtime.
 */
public interface ClinicalAcuityProtocol {

    /**
     * Returns the unique clinical protocol identifier.
     */
    String getProtocolCode();

    /**
     * Returns the target hospital ward or clinical specialty for this protocol.
     */
    String getTargetWardType();

    /**
     * Evaluates a standardized patient encounter and produces a clinical triage assessment.
     *
     * @param encounter normalized patient vital signs and laboratory values
     * @return calculated clinical risk assessment
     */
    TriageAssessment calculateAcuityRisk(PatientEncounter encounter);
}
