package SmartCare;

import java.util.ArrayList;
import java.util.List;

class Section {
    private String sectionName;
    private List<Room> roomsList = new ArrayList<>();

    public Section(String sectionName) {
        this.sectionName = sectionName;
    }

    public String getSectionName() { return sectionName; }
    public List<Room> getRooms() { return roomsList; }
    public void addRoom(Room r) { roomsList.add(r); }
}
