package SmartCare;

class LabTest extends Procedure {
    private String testType;

    public LabTest(int id, String desc, String testType) {
        super(id, desc);
        this.testType = testType;
    }

    @Override
    public String getDetails() {
        return "Lab Analysis: " + getDescription() + " (" + testType + ") [Status: " + (isCompleted() ? "Done" : "Pending") + "]";
    }
}
