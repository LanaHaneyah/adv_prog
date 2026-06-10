package SmartCare;

interface IDoctorActions {
    AdmissionRecord admitPatient(int id, Patient p, Room r, String start, String end);
    void prescribeProcedure(AdmissionRecord record, Procedure p);
    void dischargePatient(AdmissionRecord record);
    void viewPatientHistory(Patient p);
}
