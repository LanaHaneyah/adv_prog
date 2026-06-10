package SmartCare;

public class Doctor extends Actor implements IDoctorActions {
    private String specialization;

    public Doctor(int id, String name, String specialization, IResidentialStatus status) {
        super(id, name, status);
        this.specialization = specialization;
    }

    @Override
    public AdmissionRecord admitPatient(int id, Patient p, Room r, String start, String end) {
        if (r.isAvailable()) {
            System.out.println(">> Dr. " + getName() + " authorizing patient admission into Room " + r.getRoomNumber());
            return new AdmissionRecord(id, p, r, start, end);
        }
        System.out.println("❌ Admission Denied: Requested space is at maximum capacity.");
        return null;
    }

    @Override
    public void prescribeProcedure(AdmissionRecord record, Procedure p) {
        record.addProcedure(p);
        System.out.println(">> Dr. " + getName() + " prescribed procedure: " + p.getDescription());
    }

    @Override
    public void dischargePatient(AdmissionRecord record) {
        System.out.println(">> Dr. " + getName() + " signed the authorization clearance for " + record.getPatient().getName());
        record.checkout();
    }

    @Override
    public void viewPatientHistory(Patient p) {
        System.out.println(">> Dr. " + getName() + " reviewing medical history for: " + p.getName());
        p.displayProfile();
        System.out.println("   [Additional medical history would be retrieved from database]");
    }
}
