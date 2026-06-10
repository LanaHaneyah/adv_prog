package SmartCare;

import java.util.ArrayList;
import java.util.List;

class PatientReportStrategy implements IReportStrategy {
    private List<Patient> list;
    
    public PatientReportStrategy(List<Patient> list) { 
        this.list = list; 
    }

    @Override
    public List<String> gatherData() {
        List<String> lines = new ArrayList<>();
        for (Patient p : list) {
            lines.add("  - System Trace -> Active Patient Record Name: " + p.getName() + " (ID: " + p.getId() + ")");
        }
        return lines;
    }
}
