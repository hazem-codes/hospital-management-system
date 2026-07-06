import java.util.ArrayList;
import java.util.Scanner;

public class HospitalSystem {

    private ArrayList<Patient> patients = new ArrayList<>();
    private WaitingQueue waitingQueue   = new WaitingQueue();
    private UndoStack undoStack         = new UndoStack();
    private PatientTree tree            = new PatientTree();
    private int nextId = 1;
    private Scanner sc = new Scanner(System.in);

    public void run() {
        System.out.println("==========================================");
        System.out.println("   Hospital Management System");
        System.out.println("==========================================");
        int choice;
        do {
            printMenu();
            choice = readInt("Enter choice: ");
            switch (choice) {
                case 1  -> addPatient();
                case 2  -> deletePatient();
                case 3  -> updatePatient();
                case 4  -> searchPatient();
                case 5  -> displayAll();
                case 6  -> enqueuePatient();
                case 7  -> dequeuePatient();
                case 8  -> undoStack.undo();
                case 9  -> tree.inorder();
                case 10 -> tree.preorder();
                case 11 -> countItems();
                case 12 -> generateReport();
                case 13 -> sortPatients();
                case 0  -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid choice.");
            }
            System.out.println();
        } while (choice != 0);
    }

    private void printMenu() {
        System.out.println("------------------------------------------");
        System.out.println(" 1.  Add patient");
        System.out.println(" 2.  Delete patient");
        System.out.println(" 3.  Update patient");
        System.out.println(" 4.  Search patient by ID");
        System.out.println(" 5.  Display all patients");
        System.out.println(" 6.  Enqueue patient to waiting list");
        System.out.println(" 7.  Dequeue (call next patient)");
        System.out.println(" 8.  Undo last action");
        System.out.println(" 9.  Tree traversal - Inorder");
        System.out.println(" 10. Tree traversal - Preorder");
        System.out.println(" 11. Count patients");
        System.out.println(" 12. Generate report");
        System.out.println(" 13. Sort patients by name");
        System.out.println(" 0.  Exit");
        System.out.println("------------------------------------------");
    }

    private void addPatient() {
        System.out.println("--- Add Patient ---");
        String name     = readString("Name: ");
        int age         = readInt("Age: ");
        String disease  = readString("Disease: ");
        String priority = readPriority();
        Patient p = new Patient(nextId++, name, age, disease, priority);
        patients.add(p);
        tree.insert(p);
        undoStack.push("Added patient: " + p.getName() + " (ID " + p.getId() + ")");
        System.out.println("Patient added. " + p);
    }

    private void deletePatient() {
        System.out.println("--- Delete Patient ---");
        int id = readInt("Enter patient ID to delete: ");
        Patient p = findById(id);
        if (p == null) { System.out.println("Patient not found."); return; }
        patients.remove(p);
        undoStack.push("Deleted patient: " + p.getName() + " (ID " + id + ")");
        System.out.println("Deleted: " + p.getName());
    }

    private void updatePatient() {
        System.out.println("--- Update Patient ---");
        int id = readInt("Enter patient ID to update: ");
        Patient p = findById(id);
        if (p == null) { System.out.println("Patient not found."); return; }
        System.out.println("Current: " + p);
        String name    = readString("New name (Enter to keep): ");
        String disease = readString("New disease (Enter to keep): ");
        String priority = readPriority();
        if (!name.isEmpty())    p.setName(name);
        if (!disease.isEmpty()) p.setDisease(disease);
        p.setPriority(priority);
        undoStack.push("Updated patient ID " + id);
        System.out.println("Updated: " + p);
    }

    private void searchPatient() {
        System.out.println("--- Search Patient ---");
        int id = readInt("Enter patient ID: ");
        Patient p = tree.search(id);
        if (p == null) System.out.println("Patient not found.");
        else           System.out.println("Found: " + p);
    }

    private void displayAll() {
        System.out.println("--- All Patients ---");
        if (patients.isEmpty()) { System.out.println("No patients."); return; }
        for (Patient p : patients) System.out.println("  " + p);
    }

    private void enqueuePatient() {
        System.out.println("--- Enqueue to Waiting List ---");
        int id = readInt("Enter patient ID: ");
        Patient p = findById(id);
        if (p == null) { System.out.println("Patient not found."); return; }
        waitingQueue.enqueue(p);
        undoStack.push("Enqueued: " + p.getName());
    }

    private void dequeuePatient() {
        System.out.println("--- Call Next Patient ---");
        Patient p = waitingQueue.dequeue();
        if (p != null) undoStack.push("Dequeued: " + p.getName());
    }

    private void countItems() {
        System.out.println("Total patients registered : " + patients.size());
        System.out.println("Patients in waiting queue : " + waitingQueue.size());
        System.out.println("Patients in tree          : " + tree.count());
    }

    private void generateReport() {
        System.out.println("========== REPORT ==========");
        int high = 0, medium = 0, low = 0;
        for (Patient p : patients) {
            switch (p.getPriority()) {
                case "High"   -> high++;
                case "Medium" -> medium++;
                case "Low"    -> low++;
            }
        }
        System.out.println("Total patients  : " + patients.size());
        System.out.println("High priority   : " + high);
        System.out.println("Medium priority : " + medium);
        System.out.println("Low priority    : " + low);
        System.out.println("Waiting queue   : " + waitingQueue.size());
        System.out.println("============================");
    }

    private void sortPatients() {
        if (patients.isEmpty()) { System.out.println("No patients."); return; }
        for (int i = 0; i < patients.size() - 1; i++) {
            for (int j = 0; j < patients.size() - 1 - i; j++) {
                if (patients.get(j).getName()
                        .compareToIgnoreCase(patients.get(j + 1).getName()) > 0) {
                    Patient temp = patients.get(j);
                    patients.set(j, patients.get(j + 1));
                    patients.set(j + 1, temp);
                }
            }
        }
        System.out.println("Sorted by name:");
        for (Patient p : patients) System.out.println("  " + p);
        undoStack.push("Sorted patients by name");
    }

    private Patient findById(int id) {
        for (Patient p : patients)
            if (p.getId() == id) return p;
        return null;
    }

    private int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private String readString(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    private String readPriority() {
        while (true) {
            System.out.print("Priority (High / Medium / Low): ");
            String p = sc.nextLine().trim();
            if (p.equalsIgnoreCase("High") || p.equalsIgnoreCase("Medium") || p.equalsIgnoreCase("Low"))
                return p.substring(0, 1).toUpperCase() + p.substring(1).toLowerCase();
            System.out.println("Please enter High, Medium, or Low.");
        }
    }

    public static void main(String[] args) {
        HospitalSystem system = new HospitalSystem();
        system.patients.add(new Patient(system.nextId, "Ali Hassan",  28, "Flu",         "Low"));
        system.tree.insert(system.patients.get(system.patients.size()-1)); system.nextId++;
        system.patients.add(new Patient(system.nextId, "Sara Ahmed",  45, "Diabetes",    "High"));
        system.tree.insert(system.patients.get(system.patients.size()-1)); system.nextId++;
        system.patients.add(new Patient(system.nextId, "Khalid Omar", 33, "Fracture",    "Medium"));
        system.tree.insert(system.patients.get(system.patients.size()-1)); system.nextId++;
        system.patients.add(new Patient(system.nextId, "Nora Salem",  60, "Heart Issue", "High"));
        system.tree.insert(system.patients.get(system.patients.size()-1)); system.nextId++;
        system.run();
    }
}