package SmartCare;

import java.util.ArrayList;
import java.util.List;

class ProcedureReportStrategy implements IReportStrategy {
    private List<Procedure> list;
    
    public ProcedureReportStrategy(List<Procedure> list) { 
        this.list = list; 
    }

    @Override
    public List<String> gatherData() {
        List<String> lines = new ArrayList<>();
        for (Procedure p : list) {
            lines.add("  - " + p.getDetails());
        }
        return lines;
    }
}
