package SmartCare;

class Medication extends Procedure {
    private String dosage;

    public Medication(int id, String desc, String dosage) {
        super(id, desc);
        this.dosage = dosage;
    }

    @Override
    public String getDetails() {
        return "Medication Log: " + getDescription() + " | Rule: " + dosage + " [Status: " + (isCompleted() ? "Done" : "Pending") + "]";
    }
}
