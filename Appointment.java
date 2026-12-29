package hospitalmanagementsystem;

public class Appointment {
    private Patient patient;
    private Doctor doctor;
    private final AppointmentDetails details;

    // Association: references existing Patient and Doctor objects.
    // Composition: Appointment creates and owns its AppointmentDetails.
    public Appointment(Patient patient, Doctor doctor,
                       String date, String time, String room) {
        this.patient = patient;
        this.doctor = doctor;
        this.details = new AppointmentDetails(date, time, room);
    }

    public Patient getPatient() { return patient; }
    public Doctor getDoctor() { return doctor; }

    public void displayInfo() {
        System.out.println("\nAppointment");
        if (patient != null) patient.displayInfo();
        else System.out.println("Patient: not assigned");
        if (doctor != null) doctor.displayInfo();
        else System.out.println("Doctor: not assigned");
        System.out.println("Details: " + details);
    }
}
