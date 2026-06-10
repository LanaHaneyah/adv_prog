package SmartCare;

import java.util.ArrayList;
import java.util.List;

public class Nurse extends Actor implements INurseActions {
    private List<Patient> registeredPatients = new ArrayList<>();

    public Nurse(int id, String name, IResidentialStatus status) {
        super(id, name, status);
    }

    public void registerPatient(Patient p) {
        registeredPatients.add(p);
        System.out.println(">> Nurse " + getName() + " completed patient intake registration for: " + p.getName());
        FileManager.getInstance().writeToFile("patients_registry.txt", 
            "Patient ID: " + p.getId() + " | Name: " + p.getName() + " | Registered by Nurse: " + getName());
    }

    @Override
    public void viewPatientHistory(Patient p) {
        System.out.println(">> Nurse " + getName() + " reading background ledger for: " + p.getName());
        p.displayProfile();
    }

    @Override
    public void viewRequiredProcedures(AdmissionRecord record) {
        System.out.println(">> Nurse " + getName() + " reviewing required procedures for: " + record.getPatient().getName());
        List<Procedure> procedures = record.getPrescribedProcedures();
        if (procedures.isEmpty()) {
            System.out.println("   No procedures prescribed yet.");
        } else {
            System.out.println("   Total procedures: " + procedures.size());
            for (Procedure p : procedures) {
                System.out.println("   - " + p.getDetails());
            }
        }
    }

    @Override
    public void markProcedureCompleted(Procedure p) {
        p.markAsDone();
        System.out.println(">> Nurse " + getName() + " executed and verified clinical task: " + p.getDescription());
        FileManager.getInstance().writeToFile("procedures_log.txt", 
            "Procedure completed: " + p.getDescription() + " | Completed by: " + getName());
    }
}
