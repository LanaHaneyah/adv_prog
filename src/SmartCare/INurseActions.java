package SmartCare;

interface INurseActions {
	void registerPatient(Patient p);
    void viewPatientHistory(Patient p);
    void viewRequiredProcedures(AdmissionRecord record);
    void markProcedureCompleted(Procedure p);
}
