package SmartCare;

import java.util.ArrayList;
import java.util.List;

class RoomReportStrategy implements IReportStrategy {
    private List<Room> list;
    
    public RoomReportStrategy(List<Room> list) { 
        this.list = list; 
    }

    @Override
    public List<String> gatherData() {
        List<String> lines = new ArrayList<>();
        for (Room r : list) {
            lines.add("  - Ward Asset Space Vector -> " + r.getStatusString());
        }
        return lines;
    }
}
