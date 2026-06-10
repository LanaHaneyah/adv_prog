package SmartCare;

import java.util.ArrayList;
import java.util.List;

class SectionReportStrategy implements IReportStrategy {
    private List<Section> list;
    
    public SectionReportStrategy(List<Section> list) { 
        this.list = list; 
    }

    @Override
    public List<String> gatherData() {
        List<String> lines = new ArrayList<>();
        for (Section s : list) {
            lines.add("  - Hospital Section: " + s.getSectionName() + " (Total Rooms: " + s.getRooms().size() + ")");
        }
        return lines;
    }
}
