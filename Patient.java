package hospitalmanagementsystem;

public class Patient extends Person implements Billable {
    private String diagnosis;
    private double outstandingBalance;

    public Patient() {
        super();
        this.diagnosis = "Not assigned";
        this.outstandingBalance = 0.0;
    }

    public Patient(String name, int age, String diagnosis, double outstandingBalance) {
        super(name, age);
        this.diagnosis = isValidText(diagnosis) ? diagnosis.trim() : "Not assigned";
        this.outstandingBalance = isValidMoney(outstandingBalance)
                ? outstandingBalance : 0.0;
    }

    private boolean isValidText(String value) {
        return value != null && !value.isBlank();
    }

    private boolean isValidMoney(double value) {
        return Double.isFinite(value) && value >= 0.0;
    }

    private boolean isValidTransaction(double amount) {
        return Double.isFinite(amount) && amount > 0.0;
    }

    public String getDiagnosis() { return diagnosis; }
    public double getOutstandingBalance() { return outstandingBalance; }

    public boolean setDiagnosis(String diagnosis) {
        if (!isValidText(diagnosis)) return false;
        this.diagnosis = diagnosis.trim();
        return true;
    }

    // No public balance setter: balance changes only through business operations.
    @Override
    public boolean addCharge(double amount) {
        if (!isValidTransaction(amount)) return false;
        double newBalance = outstandingBalance + amount;
        if (!Double.isFinite(newBalance)) return false;
        outstandingBalance = newBalance;
        return true;
    }

    @Override
    public boolean payBill(double amount) {
        if (!isValidTransaction(amount) || amount > outstandingBalance) return false;
        outstandingBalance -= amount;
        return true;
    }

    // Demonstrates access to the protected inherited id field.
    public String getPatientRecordCode() {
        return "PAT-" + id;
    }

    @Override
    public void displayInfo() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "Patient{id=" + getId() + ", name='" + getName()
                + "', age=" + getAge() + ", diagnosis='" + diagnosis
                + "', outstandingBalance=" + outstandingBalance + "}";
    }
}
