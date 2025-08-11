package crud; // Package name: 'crud' — all related classes should be in this package

import java.util.*; // Importing Java's utility package for Scanner

// Controller class handles the main dashboard menu and user interactions
public class Controller {
    
    // Scanner object to read input from the console
    Scanner s = new Scanner(System.in);
    
    // Dao object (data access object) for performing operations on student data
    Dao dashboard = new Dao();
    
    // This method starts the dashboard application
    public void start() {
        while (true) { // Infinite loop to keep the menu running until exit
            System.out.println("----------------------------------------------");
            System.out.println("Welcome to our dashboard");
            System.out.println("1. Add student");
            System.out.println("2. Display all students");
            System.out.println("3. Update age");
            System.out.println("4. Delete by ID");
            System.out.println("5. Exit");
            System.out.println("Enter your choice: ");
            
            int ch = s.nextInt(); // Read the user’s choice
            
            // Switch-case for handling menu options
            switch (ch) {
            
            case 1: // Add a new student
                System.out.println("Enter the ID: ");
                int id = s.nextInt();
                System.out.println("Enter your name: ");
                String name = s.next();
                System.out.println("Enter the age: ");
                int age = s.nextInt();
                dashboard.addstudent(new Students(id, name, age)); // Create new student and add to database
                break;
                
            case 2: // Display all students
                System.out.println("ID   Name   Age");
                dashboard.getallstudent();
                break;
                
            case 3: // Update student's age by ID
                System.out.println("Enter your new age: ");
                age = s.nextInt();
                System.out.println("Enter your ID: ");
                id = s.nextInt();
                dashboard.updateage(id, age);
                break;
                
            case 4: // Delete a student by ID
                System.out.println("Enter your ID: ");
                id = s.nextInt();
                dashboard.deletebyid(id);
                break;
                
            case 5: // Exit the application
                System.out.println("Exiting the application. Thank you!!!");
                System.exit(0); // Terminates the program
                break;
                
            default: // Invalid menu option
                System.out.println("Invalid input. Please try again.");
            }
        }
    }
}
