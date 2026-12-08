# CSS 217 Final, Problem Set 03, Group 40

Run:

    javac *.java && java Main

Pipeline: HL7Reader / CSVReader (Adapter) -> PatientEncounter -> ClinicalAcuityProtocol (Strategy)
-> TriageAssessment -> report layers (Decorator), all behind ClinicalIntakeFacade (Facade).

Input formats:
- CSV: id,hr,sbp,rr,lactate,isolation,age
- HL7: PID|1||id, then OBX lines with HR, SYSBP, RR, LAC, ISO, AGE

ReaderSelfCheck.java is a separate check of the two readers: java ReaderSelfCheck
