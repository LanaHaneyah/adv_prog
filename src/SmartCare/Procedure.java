package SmartCare;

abstract class Procedure {
    private int procedureID;
    private String description;
    private boolean isCompleted = false;

    public Procedure(int procedureID, String description) {
        this.procedureID = procedureID;
        this.description = description;
    }

    public String getDescription() { return description; }
    public boolean isCompleted() { return isCompleted; }
    public void markAsDone() { this.isCompleted = true; }

    public abstract String getDetails();
}
