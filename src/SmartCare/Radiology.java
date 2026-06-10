package SmartCare;

class Radiology extends Procedure {
    public Radiology(int id, String desc) { 
        super(id, desc); 
    }

    @Override
    public String getDetails() {
        return "Radiology Image Scan: " + getDescription() + " [Status: " + (isCompleted() ? "Done" : "Pending") + "]";
    }
}
