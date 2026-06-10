package SmartCare;

class Room {
    private int roomNumber;
    private String roomType;
    private int capacity;
    private int currentOccupancy;

    public Room(int roomNumber, String roomType, int capacity) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.capacity = capacity;
        this.currentOccupancy = 0;
    }

    public int getRoomNumber() { return roomNumber; }
    public boolean isAvailable() { return currentOccupancy < capacity; }

    public boolean occupyBed() {
        if (isAvailable()) {
            currentOccupancy++;
            return true;
        }
        return false;
    }

    public void vacateBed() {
        if (currentOccupancy > 0) {
            currentOccupancy--;
        }
    }

    public String getStatusString() {
        return "Room #" + roomNumber + " [" + roomType + "] Space Allocated: " + currentOccupancy + "/" + capacity;
    }
}
