package hospitalmanagementsystem;

public class Person {
    protected int id;
    private String name;
    private int age;
    private static int idGenerator = 1;

    public Person() {
        this.id = idGenerator++;
        this.name = "Unknown";
        this.age = 0;
    }

    public Person(String name, int age) {
        this.id = idGenerator++;
        this.name = isValidName(name) ? name.trim() : "Unknown";
        this.age = isValidAge(age) ? age : 0;
    }

    private boolean isValidName(String value) {
        return value != null && !value.isBlank();
    }

    private boolean isValidAge(int value) {
        return value >= 0 && value <= 120;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }

    public boolean setName(String name) {
        if (!isValidName(name)) return false;
        this.name = name.trim();
        return true;
    }

    public boolean setAge(int age) {
        if (!isValidAge(age)) return false;
        this.age = age;
        return true;
    }

    // Package-private helper: available to other classes in this package.
    String identityLabel() {
        return "ID " + id + " - " + name;
    }

    public void displayInfo() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "Person{id=" + id + ", name='" + name + "', age=" + age + "}";
    }
}
