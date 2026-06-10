package SmartCare;

class ForeignerStatus implements IResidentialStatus {
    private long residencyNo;
    private String nationality;

    public ForeignerStatus(long residencyNo, String nationality) {
        this.residencyNo = residencyNo;
        this.nationality = nationality;
    }

    @Override
    public String getIdentityDetails() {
        return "Non-Jordanian Resident [Residency No: " + residencyNo + ", Nationality: " + nationality + "]";
    }
}
