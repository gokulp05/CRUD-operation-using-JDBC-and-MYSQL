package crud; // Package name — all related classes should be in this package
public class Students {
    
    // Private fields — encapsulation ensures data safety
    private int id;       // Unique student ID
    private String name;  // Student's name
    private int age;      // Student's age
    
    /**
     * Constructor to initialize a new student object
     * @param id   Student ID
     * @param name Student name
     * @param age  Student age
     */
    public Students(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }
    
    // Getter for ID
    public int getId() {
        return id;
    }
    
    // Getter for name
    public String getName() {
        return name;
    }
    
    // Getter for age
    public int getAge() {
        return age;
    }
}
