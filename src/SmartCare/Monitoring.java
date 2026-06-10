package SmartCare;

class Monitoring extends Procedure {
    private String measurementType;
    private String targetValue;

    public Monitoring(int id, String desc, String measurementType, String targetValue) {
        super(id, desc);
        this.measurementType = measurementType;
        this.targetValue = targetValue;
    }

    @Override
    public String getDetails() {
        return "Monitoring Measurement: " + getDescription() + " (" + measurementType + 
               " - Target: " + targetValue + ") [Status: " + (isCompleted() ? "Done" : "Pending") + "]";
    }
}
