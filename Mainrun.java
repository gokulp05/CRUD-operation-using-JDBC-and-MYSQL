package crud; // Package name — all related classes should be in this package

import java.sql.*;   // Importing SQL package (not directly used here, but may be in other classes)
import java.util.*;  // Importing utilities (not directly used here, but kept for consistency)

/**
 * Mainrun class — the entry point for the application.
 * This class contains the main() method that starts the program.
 */
public class Mainrun {
    
    // The main() method — JVM starts execution here
    public static void main(String[] args) {
        
        // Create a Controller object to handle user interactions
        Controller con = new Controller();
        
        // Start the dashboard menu loop
        con.start();
    }
}
