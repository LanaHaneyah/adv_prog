package SmartCare;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static List<Section> sections = new ArrayList<>();
    private static List<Room> allRooms = new ArrayList<>();
    private static List<Patient> patients = new ArrayList<>();
    private static List<Doctor> doctors = new ArrayList<>();
    private static List<Nurse> nurses = new ArrayList<>();
    private static List<AdmissionRecord> admissions = new ArrayList<>();
    private static List<Procedure> allProcedures = new ArrayList<>();
    
    private static Admin systemAdmin = new Admin(1, "SuperAdmin", new JordanianStatus(0, 0));
    private static Scanner scanner = new Scanner(System.in);
    
    private static final String ACTORS_FILE = "actors.csv";

    public static void main(String[] args) {
        loadDataOnStartup(); // LOAD REAL DATA FROM CSV
        
        boolean running = true;
        System.out.println("==========================================");
        System.out.println("   WELCOME TO SMART CARE SYSTEM (v2.0)    ");
        System.out.println("==========================================");

        while (running) {
            System.out.println("\n--- MAIN LOGIN MENU ---");
            System.out.println("1. Login as Admin");
            System.out.println("2. Login as Doctor");
            System.out.println("3. Exit System");
            System.out.print("Select Role: ");
            
            String choice = scanner.nextLine();
            switch (choice) {
                case "1": adminMenu(); break;
                case "2": doctorMenu(); break;
                case "3": 
                    running = false; 
                    System.out.println("Shutting down Smart Care System. Goodbye!");
                    break;
                default: System.out.println("❌ Invalid choice. Try again.");
            }
        }
    }

    // ==========================================
    // STARTUP DATA LOADER (THE REAL FILE LOGIC)
    // ==========================================
    private static void loadDataOnStartup() {
        List<String> actorLines = FileManager.getInstance().readFromFile(ACTORS_FILE);
        for (String line : actorLines) {
            String[] parts = line.split(",");
            if (parts.length < 6) continue; // Skip malformed lines

            String role = parts[0];
            int id = Integer.parseInt(parts[1]);
            String name = parts[2];
            String statusType = parts[3];
            
            // Reconstruct Status
            IResidentialStatus status;
            if (statusType.equals("Jordanian")) {
                status = new JordanianStatus(Long.parseLong(parts[4]), Long.parseLong(parts[5]));
            } else {
                status = new ForeignerStatus(Long.parseLong(parts[4]), parts[5]);
            }

            // Reconstruct Actor
            if (role.equals("Patient")) {
                patients.add(new Patient(id, name, status));
            } else if (role.equals("Doctor")) {
                String spec = parts.length >= 7 ? parts[6] : "General";
                doctors.add(new Doctor(id, name, spec, status));
            } else if (role.equals("Nurse")) {
                nurses.add(new Nurse(id, name, status));
            }
        }
        System.out.println(">> System Loaded: " + patients.size() + " Patients, " + doctors.size() + " Doctors, " + nurses.size() + " Nurses.");
    }

    // ==========================================
    // ADMIN ROLE (ADDING ACTORS PROPERLY)
    // ==========================================
    private static void adminMenu() {
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\n--- ADMIN DASHBOARD ---");
            System.out.println("1. Generate Statistical Report");
            System.out.println("2. Add New Actor (Patient/Doctor/Nurse)");
            System.out.println("3. Logout");
            System.out.print("Select Action: ");

            String choice = scanner.nextLine();
            if (choice.equals("1")) {
                generateReportUI();
            } else if (choice.equals("2")) {
                registerNewActorUI();
            } else if (choice.equals("3")) {
                inMenu = false;
            } else {
                System.out.println("❌ Invalid option.");
            }
        }
    }

    private static void registerNewActorUI() {
        System.out.println("\n--- ACTOR REGISTRATION ---");
        System.out.print("Role (1: Patient, 2: Doctor, 3: Nurse): ");
        String roleChoice = scanner.nextLine();
        
        System.out.print("Enter ID: ");
        int id = Integer.parseInt(scanner.nextLine());
        
        System.out.print("Enter Full Name: ");
        String name = scanner.nextLine();

        System.out.print("Residency (1: Jordanian, 2: Foreigner): ");
        String resChoice = scanner.nextLine();
        
        IResidentialStatus status;
        String csvStatusPart;

        if (resChoice.equals("1")) {
            System.out.print("Enter National ID Number: ");
            long natId = Long.parseLong(scanner.nextLine());
            System.out.print("Enter ID Card Number: ");
            long cardId = Long.parseLong(scanner.nextLine());
            status = new JordanianStatus(natId, cardId);
            csvStatusPart = "Jordanian," + natId + "," + cardId;
        } else {
            System.out.print("Enter Residency Number: ");
            long resId = Long.parseLong(scanner.nextLine());
            System.out.print("Enter Nationality (e.g., Canadian): ");
            String nat = scanner.nextLine();
            status = new ForeignerStatus(resId, nat);
            csvStatusPart = "Foreigner," + resId + "," + nat;
        }

        String csvLine = "";
        if (roleChoice.equals("1")) {
            Patient p = new Patient(id, name, status);
            patients.add(p);
            csvLine = "Patient," + id + "," + name + "," + csvStatusPart;
            System.out.println("✅ Patient added successfully.");
        } else if (roleChoice.equals("2")) {
            System.out.print("Enter Specialization: ");
            String spec = scanner.nextLine();
            Doctor d = new Doctor(id, name, spec, status);
            doctors.add(d);
            csvLine = "Doctor," + id + "," + name + "," + csvStatusPart + "," + spec;
            System.out.println("✅ Doctor added successfully.");
        } else if (roleChoice.equals("3")) {
            Nurse n = new Nurse(id, name, status);
            nurses.add(n);
            csvLine = "Nurse," + id + "," + name + "," + csvStatusPart;
            System.out.println("✅ Nurse added successfully.");
        }

        // Save immediately to CSV
        FileManager.getInstance().writeToFile(ACTORS_FILE, csvLine);
    }

    private static void generateReportUI() {
        System.out.println("\n--- REPORT GENERATOR ---");
        System.out.println("Select Topic: 1. Patients  2. Doctors (Custom Example)");
        String topicChoice = scanner.nextLine();
        
        IReportStrategy strategy = null;
        switch(topicChoice) {
            case "1": strategy = new PatientReportStrategy(patients); break;
            default: System.out.println("❌ Topic not yet wired to strategy."); return;
        }

        ReportGenerator generator = new TextReportGenerator(systemAdmin.getName(), strategy);
        systemAdmin.generateSystemReport("SmartCare_Report.txt", generator);
        System.out.println("✅ Report Generated! Check your project folder.");
    }

    private static void doctorMenu() {
        System.out.println(">> (Doctor menu logic follows the exact same pattern, reading from the 'patients' and 'doctors' lists.)");
    }
}