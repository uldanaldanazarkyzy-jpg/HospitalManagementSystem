package hospitalmanagementsystem;

import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    private static final Patient[] patients = {
            new Patient("Amina Sadykova", 28, "Migraine", 5000),
            new Patient(),
            new Patient("Daniyar Bekov", 45, "Hypertension", 12000)
    };

    private static final Doctor[] doctors = {
            new Doctor("Aigerim Omarova", 39, "Cardiology", 450000),
            new Doctor(),
            new Doctor("Nurlan Karimov", 51, "Neurology", 520000)
    };

    private static final Department[] departments = {
            new Department("Cardiology", new Doctor[]{doctors[0]}),
            new Department("Neurology", new Doctor[]{doctors[2], doctors[1]})
    };

    private static final Appointment[] appointments = {
            new Appointment(patients[0], doctors[0], "2026-12-30", "10:00", "Room 101"),
            new Appointment(patients[1], doctors[2], "2026-12-30", "11:30", "Room 204"),
            new Appointment(patients[2], doctors[0], "2026-12-31", "09:15", "Room 101")
    };

    public static void main(String[] args) {
        demonstratePolymorphism();

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ");

            switch (choice) {
                case 1 -> displayPatients();
                case 2 -> displayDoctors();
                case 3 -> displayDepartments();
                case 4 -> displayAppointments();
                case 5 -> findPerson();
                case 6 -> addPatientCharge();
                case 7 -> payPatientBill();
                case 8 -> updateDoctorSpecialization();
                case 0 -> {
                    running = false;
                    System.out.println("Application closed. Goodbye!");
                }
                default -> System.out.println("Error: invalid menu option.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n===== HOSPITAL MANAGEMENT SYSTEM =====");
        System.out.println("1 - Display all patients");
        System.out.println("2 - Display all doctors");
        System.out.println("3 - Display departments and their doctors");
        System.out.println("4 - Display appointments and their details");
        System.out.println("5 - Find a person by ID");
        System.out.println("6 - Add a patient charge");
        System.out.println("7 - Pay a patient bill");
        System.out.println("8 - Update a doctor's specialization");
        System.out.println("0 - Exit");
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) return scanner.nextInt();
            System.out.println("Error: enter a whole number.");
            scanner.next();
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextDouble()) return scanner.nextDouble();
            System.out.println("Error: enter a numeric amount.");
            scanner.next();
        }
    }

    private static void displayPatients() {
        for (Patient patient : patients) patient.displayInfo();
    }

    private static void displayDoctors() {
        for (Doctor doctor : doctors) doctor.displayInfo();
    }

    private static void displayDepartments() {
        for (Department department : departments) department.displayInfo();
    }

    private static void displayAppointments() {
        for (Appointment appointment : appointments) appointment.displayInfo();
    }

    private static Person findPersonById(int id) {
        for (Patient patient : patients) if (patient.getId() == id) return patient;
        for (Doctor doctor : doctors) if (doctor.getId() == id) return doctor;
        return null;
    }

    private static void findPerson() {
        int id = readInt("Enter person ID: ");
        Person person = findPersonById(id);
        if (person == null) {
            System.out.println("Error: no person found with ID " + id + ".");
        } else {
            person.displayInfo();
        }
    }

    private static Patient findPatientById(int id) {
        for (Patient patient : patients) if (patient.getId() == id) return patient;
        return null;
    }

    private static Doctor findDoctorById(int id) {
        for (Doctor doctor : doctors) if (doctor.getId() == id) return doctor;
        return null;
    }

    private static void addPatientCharge() {
        int id = readInt("Enter patient ID: ");
        Patient patient = findPatientById(id);
        if (patient == null) {
            System.out.println("Error: patient not found.");
            return;
        }
        double amount = readDouble("Enter charge amount: ");
        if (patient.addCharge(amount)) {
            System.out.println("Success. New balance: " + patient.getOutstandingBalance());
        } else {
            System.out.println("Error: charge rejected. Balance unchanged.");
        }
    }

    private static void payPatientBill() {
        int id = readInt("Enter patient ID: ");
        Patient patient = findPatientById(id);
        if (patient == null) {
            System.out.println("Error: patient not found.");
            return;
        }
        double amount = readDouble("Enter payment amount: ");
        if (patient.payBill(amount)) {
            System.out.println("Success. Remaining balance: " + patient.getOutstandingBalance());
        } else {
            System.out.println("Error: payment rejected. Balance unchanged.");
        }
    }

    private static void updateDoctorSpecialization() {
        int id = readInt("Enter doctor ID: ");
        Doctor doctor = findDoctorById(id);
        if (doctor == null) {
            System.out.println("Error: doctor not found.");
            return;
        }
        System.out.print("Enter new specialization: ");
        scanner.nextLine(); // consume newline left by nextInt
        String specialization = scanner.nextLine();
        if (doctor.setSpecialization(specialization)) {
            System.out.println("Success. Doctor specialization updated.");
            System.out.println("Appointments referencing this doctor will show the new value.");
        } else {
            System.out.println("Error: specialization cannot be blank.");
        }
    }

    private static void demonstratePolymorphism() {
        System.out.println("===== POLYMORPHISM DEMONSTRATION =====");
        Person[] people = {
                patients[0], doctors[0], patients[1], doctors[1], patients[2], doctors[2]
        };
        for (Person person : people) {
            person.displayInfo(); // overridden method selected at runtime
        }
        System.out.println("Patient record example: " + patients[0].getPatientRecordCode());
        System.out.println("Person is the direct superclass of Patient and Doctor.");
        System.out.println("Object is their indirect superclass.");
    }
}
