package hospitalmanagementsystem;

public class Department {
    private String name;
    private Doctor[] doctors;

    // Aggregation: Doctor objects are created outside this Department.
    public Department(String name, Doctor[] doctors) {
        this.name = (name != null && !name.isBlank()) ? name.trim() : "Not assigned";
        this.doctors = doctors == null ? new Doctor[0] : doctors.clone();
    }

    public String getName() { return name; }

    public void displayInfo() {
        System.out.println("\nDepartment: " + name);
        if (doctors.length == 0) {
            System.out.println("No doctors assigned.");
            return;
        }
        for (Doctor doctor : doctors) {
            if (doctor != null) {
                // Package-private helper called from another class in same package.
                System.out.println(doctor.identityLabel());
                doctor.displayInfo();
            }
        }
    }
}
