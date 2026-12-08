// OWNER: Zhumatay Dina | ID: 240107023 | PATTERN: Strategy

/**
 * Defines a clinical triage scoring protocol for evaluating acute patient deterioration.
 * Implementations can be swapped dynamically per hospital ward at runtime.
 *
 * AI_Contribution_Member2:20%
 *
 * - Javadoc Comments: Formatted the English Javadoc headers and inline comments cleanly across the four .java files.
 * - Clinical Guidance Phrasing: Refined the wording of the clinicalGuidance strings inside TriageAssessment (e.g., "Initiate Sepsis-6 bundle immediately...") so they read like authentic hospital triage instructions.
 * - Edge-Case Review: Verified defensive null-checks (if (encounter == null)) and magic-number constants (QSOFA_RESPIRATORY_THRESHOLD, etc.) for cleaner code style.
 *
 *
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
