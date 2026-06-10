package SmartCare;

import java.util.ArrayList;
import java.util.List;

class AdmissionRecord {
    private int admissionID;
    private Patient patient;
    private Room room;
    private String startDate;
    private String endDate;
    private List<Procedure> prescribedProcedures = new ArrayList<>();

    public AdmissionRecord(int id, Patient p, Room r, String start, String end) {
        this.admissionID = id;
        this.patient = p;
        this.room = r;
        this.startDate = start;
        this.endDate = end;
        
        r.occupyBed();
        logStateChange("PATIENT ADMITTED SUCCESSFULLY");
    }

    public Patient getPatient() { return patient; }
    public void addProcedure(Procedure p) { prescribedProcedures.add(p); }
    public List<Procedure> getPrescribedProcedures() { return prescribedProcedures; }
    
    public void extendPeriod(String newEndDate) {
        String oldEndDate = this.endDate;
        this.endDate = newEndDate;
        System.out.println(">> Admission period extended from " + oldEndDate + " to " + newEndDate);
        FileManager.getInstance().writeToFile("live_admissions_log.txt", 
            ">> EVENT [PERIOD EXTENDED] ID: " + admissionID + " | Patient: " + patient.getName() + 
            " | Old End: " + oldEndDate + " | New End: " + newEndDate);
    }

    public void checkout() {
        room.vacateBed();
        logStateChange("PATIENT DISCHARGED SUCCESSFULLY");
    }

    private void logStateChange(String actionTag) {
        String eventMessage = ">> EVENT [" + actionTag + "] ID: " + admissionID + " | Target: " + patient.getName() + " | Allocated: " + room.getStatusString();
        FileManager.getInstance().writeToFile("live_admissions_log.txt", eventMessage);
    }

    public String getSummary() {
        return "Admission #" + admissionID + " | Patient: " + patient.getName() + " | " + room.getStatusString();
    }
}
