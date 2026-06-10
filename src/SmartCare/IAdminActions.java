package SmartCare;

interface IAdminActions {
    void addNewRoom(Section section, Room room);
    void generateSystemReport(String path, ReportGenerator generator);
    
    // 🚀 ADD THIS LINE (And you can remove addDoctor, addNurse, etc. from here)
    void addActor(Actor actor); 
    void addSection(Section section);
}