package SmartCare;

public class Admin extends Actor implements IAdminActions {
    // 1. Constructor (KEEP THIS)
    public Admin(int id, String name, IResidentialStatus status) {
        super(id, name, status);
    }

    // 2. Add New Room Method (KEEP THIS)
    @Override
    public void addNewRoom(Section section, Room room) {
        section.addRoom(room);
        System.out.println(">> Admin updated regional maps. Added Room #" + room.getRoomNumber() + " to " + section.getSectionName());
    }

    // 3. Generate Report Method (KEEP THIS)
    @Override
    public void generateSystemReport(String path, ReportGenerator generator) {
        System.out.println(">> Admin initializing audit pipeline extraction...");
        generator.generateReport(path);
    }

    // 4. Your New Polymorphic Method (INSERTED TO REPLACE THE OLD THREE)
    @Override
    public void addActor(Actor actor) {
        System.out.println(">> Admin registered new " + actor.getClass().getSimpleName() + ": " + actor.getName());
        FileManager.getInstance().writeToFile(actor.getClass().getSimpleName().toLowerCase() + "s_registry.txt", 
            actor.getClass().getSimpleName() + " ID: " + actor.getId() + " | Name: " + actor.getName());
    }

    // 5. Add Section Method (KEEP THIS)
    @Override
    public void addSection(Section section) {
        System.out.println(">> Admin created new Section: " + section.getSectionName());
        FileManager.getInstance().writeToFile("sections_registry.txt", "Section: " + section.getSectionName());
    }
}