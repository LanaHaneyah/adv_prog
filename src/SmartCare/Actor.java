package SmartCare;

abstract class Actor {
    private int id;
    private String name;
    protected IResidentialStatus status; // The Bridge Connection

    public Actor(int id, String name, IResidentialStatus status) {
        this.id = id;
        this.name = name;
        this.status = status;
    }

    public int getId() { return id; }
    public String getName() { return name; }

    public void displayProfile() {
        System.out.println("Profile -> ID: " + id + " | Name: " + name + " | Identity Info: " + status.getIdentityDetails());
    }
}
