package SmartCare;

class JordanianStatus implements IResidentialStatus {
    private long nationalNumber;
    private long idCardNumber;

    public JordanianStatus(long nationalNumber, long idCardNumber) {
        this.nationalNumber = nationalNumber;
        this.idCardNumber = idCardNumber;
    }

    @Override
    public String getIdentityDetails() {
        return "Jordanian Citizen [National ID: " + nationalNumber + ", Card No: " + idCardNumber + "]";
    }
}
