package crud; // Package name: 'crud' — all related classes should be in this package

import java.sql.*;  // For database connection and SQL operations
import java.util.*; // (Not actually used in this class — could be removed)

// Data Access Object (DAO) class for performing CRUD operations on Students table
public class Dao {
    
    // JDBC connection object
    Connection con;
    
    // Constructor — establishes a connection to the MySQL database
    public Dao() {
        try {
            // Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Connect to database: 'student' (DB name), user 'root', password 'Gokul@sql'
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/student",
                "root",
                "Gokul@sql"
            );
        } catch (Exception e) {
            System.out.print(e); // Print error if connection fails
        }
    }
    
    // Add a student record to the database
    public void addstudent(Students s) {
        String query = "INSERT INTO Students VALUES (?, ?, ?)";
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, s.getId());    // Set ID
            ps.setString(2, s.getName()); // Set Name
            ps.setInt(3, s.getAge());     // Set Age
            
            ps.executeUpdate(); // Execute the INSERT statement
            System.out.println("{" + s.getName() + " added successfully}");
        } catch (Exception e) {
            System.out.print(e); // Print any error during insertion
        }
    }
    
    // Display all student records from the database
    public void getallstudent() {
        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM Students"); // Retrieve all rows
            
            // Loop through each row and print the data
            while (rs.next()) {
                System.out.println(
                    rs.getInt(1) + " " +  // ID
                    rs.getString(2) + " " + // Name
                    rs.getInt(3)             // Age
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    // Update the age of a student by ID
    public void updateage(int id, int age) {
        String query = "UPDATE Students SET age=? WHERE id=?";
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, age); // Set new age
            ps.setInt(2, id);  // Set ID for the WHERE clause
            
            ps.executeUpdate(); // Execute the UPDATE statement
            System.out.println("Updated successfully");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    // Delete a student record by ID
    public void deletebyid(int id) {
        String query = "DELETE FROM Students WHERE id=?";
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id); // Set ID for deletion
            
            ps.executeUpdate(); // Execute the DELETE statement
            System.out.println("Deleted successfully");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
