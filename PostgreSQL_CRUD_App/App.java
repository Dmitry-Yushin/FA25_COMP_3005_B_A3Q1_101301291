/**********************************************************************************************************
 * Project Name: PostgreSQL_CRUD_App                                                                      *
 * Project Type: COMP 3005 B Assignment 3 Question 1                                                      *
 * Author: Dmitry Yushin                                                                                  *
 * Student ID: 101301291                                                                                  *
 * Date Started: Monday, October 27, 2025                                                                 *
 * Date Finished: Saturday, November 1, 2025                                                              *
 *                                                                                                        *
 * Used Programming Languages: Java, SQL.                                                                 *
 * Used Technologies: Visual Studio Code, PostgreSQL 18, pgAdmin 4, Java Database Connectivity (JDBC).    *
 *                                                                                                        *
 * Description:                                                                                           *
 *                                                                                                        *
 * This project is a past of COMP 3005 assignment 3 submission package. The program organizes user's      *
 * communication with a PostgreSQL database table called 'students' by default. There are five operations *
 * provided, where four of them (2-5) are mandatory for assignment complication, and the rest (1 and 6)   *
 * are for easier testing:                                                                                *
 * 1) Setting the table to default (initial) data;                                                        *
 * 2) Displaying all records listed in the table;                                                         *
 * 3) Adding a new record;                                                                                *
 * 4) Updating an existing record's email address;                                                        *
 * 5) Deleting an existing record;                                                                        *
 * 6) Finishing the program.                                                                              *
 *                                                                                                        *
 * Each record defines students' data and contains five attributes from the first to the last one:        *
 * 1. Student ID number - Integer, Primary Key, Auto-increment;                                           *
 * 2. Student first name - Text, Not Null;                                                                *
 * 3. Student last name - Text, Not Null;                                                                 *
 * 4. Student email - Text, Not Null, Unique;                                                             *
 * 5. Date of enrollment - Date.                                                                          *
 *                                                                                                        *
 * The program contains two independent classes. App class is the main one and contains all functional    *
 * components. DBConfig class is a supporting class containing all data needed to connect to a            *
 * PostreSQL database.                                                                                    *
 *                                                                                                        *
 * To start the program, follow the instructions written in README file.                                  *
 **********************************************************************************************************/


import java.sql.Statement;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.sql.Date;



public class App {

    // Scanner object is used for collecting user's data from the keybord in multiple methods
    private static Scanner scanner = new Scanner(System.in);

    // Main function method
    public static void main(String[] args) {

        App app = new App();

        System.out.print("\nChoose a preferred operation to apply on '" + DBConfig.TABLE + "' table:\n" + //
                         "1. Set the default data\n" + //
                         "2. List all students\n" + //
                         "3. Add a student\n" + //
                         "4. Update student email\n" + //
                         "5. Delete a student\n" + //
                         "6. Exit\n\n");

        // User is allowed to choose any of the listed options until the last one is chosen
        while (optionChoosing()) {
            System.out.print("\nChoose a preferred operation to apply on '" + DBConfig.TABLE + "' table:\n" + //
                             "1. Set the default data\n" + //
                             "2. List all students\n" + //
                             "3. Add a student\n" + //
                             "4. Update student email\n" + //
                             "5. Delete a student\n" + //
                             "6. Exit\n\n");
        }

        app.scanner.close();
        System.out.println("Program exited successfully");
        
    }


    // Method chooses an operation method to call based on the user's choise
    public static boolean optionChoosing() {
        
        int choise = -1; // number of the chosen operation
        int student_id = -1; // student ID number
        String first_name, last_name, email, enrollment_date; // student textual attributes
        
        // Read user's choise and check it for validity
        while (true) {
            System.out.print("Your choise: ");
            try {choise = scanner.nextInt();} catch (InputMismatchException e) {choise = -1; scanner.nextLine();}
            System.out.println();
            if (choise < 0 || choise > 6) System.out.println("Please, choose one of the listed options only");
            else break;
        }
        
        // Choose an appropriate operation
        switch(choise) {

            case 1:
                initializeTable();
                break;

            case 2:
                getAllStudents();
                break;

            case 3:

                // Read new student first name, last name, email and enrollment date to add
                scanner.nextLine();
                System.out.print("Enter new student first name: ");
                first_name = scanner.nextLine();
                System.out.print("Enter new student last name: ");
                last_name = scanner.nextLine();
                System.out.print("Enter new student email: ");
                email = scanner.nextLine();
                enrollment_date = enterDate();
                
                addStudent(first_name, last_name, email, enrollment_date);
                break;

            case 4:

                // Read student ID and new email address to update
                System.out.print("Enter the student id: ");
                try {student_id = scanner.nextInt();} catch (InputMismatchException e) {}
                scanner.nextLine();
                System.out.print("Enter new email address: ");
                email = scanner.nextLine();
                
                updateStudentEmail(student_id, email);
                break;

            case 5:

                // Read student ID to delete
                System.out.print("Enter the student id: ");
                try {student_id = scanner.nextInt();} catch (InputMismatchException e) {}
                
                deleteStudent(student_id);
                break;

            case 6: 
                
                System.out.println("Exiting the program...");
                return false;
        }
        
        return true;
    }

    // Form date value for validation
    public static String enterDate() {

        int date, year, month, day; // Date value is read in the form <Year><Month><Day>

        // Read the date of enrollment and check it for validation
        while (true) {

            System.out.print("Enter new student date of enrollment in the form 'YearMonthDay' as a whole number: ");
            try {date = scanner.nextInt();} catch (InputMismatchException e) {date = 0; scanner.nextLine();}
            System.out.println();

            // Decompose date value into year, month and day values
            year = date / 10000;
            month = (date / 100) % 100;
            day = date % 100;

            // Check the date value validation
            if (year < 0 || month < 1 || month > 12 || day < 1 || day > 31) System.out.println("Wrond date format");
            else break;
        }

        return String.format("%04d-%02d-%02d", year, month, day);
    }


    // Set the table to default data
    public static void initializeTable() {
        
        try {
            
            Connection connection = DriverManager.getConnection(DBConfig.URL, DBConfig.USER, DBConfig.PASSWORD);
            Statement statement = connection.createStatement();
            
            // Destroy the existing table (to drop auto-incrementing student ID)
            statement.executeUpdate("DROP TABLE IF EXISTS " + DBConfig.TABLE + ";");
            
            // Create a new table
            statement.executeUpdate("CREATE TABLE " + DBConfig.TABLE + " (" + //
                                    "student_id SERIAL PRIMARY KEY," + //
                                    "first_name VARCHAR(255) NOT NULL," + //
                                    "last_name VARCHAR(255) NOT NULL," + //
                                    "email VARCHAR(255) NOT NULL UNIQUE," + //
                                    "enrollment_date DATE);");

            // Fill new table with a default data
            statement.executeUpdate("INSERT INTO " + DBConfig.TABLE + " (first_name, last_name, email, enrollment_date) VALUES" + //
                                    "('John', 'Doe', 'john.doe@example.com', '2023-09-01')," + //
                                    "('Jane', 'Smith', 'jane.smith@example.com', '2023-09-01')," + //
                                    "('Jim', 'Beam', 'jim.beam@example.com', '2023-09-02');");

            statement.close();
            connection.close();
            System.out.println("Students list successfully set to the default data");

        } catch (SQLException exception) {
            System.out.println("Invalid SQL query requested");
            exception.printStackTrace();
        }
    }


    // Display all records listed in the table;
    public static void getAllStudents() {

        try {

            Connection connection = DriverManager.getConnection(DBConfig.URL, DBConfig.USER, DBConfig.PASSWORD);
            Statement statement = connection.createStatement();
            
            String SQL = "SELECT * FROM " + DBConfig.TABLE + ";";
            ResultSet result = statement.executeQuery(SQL);
            System.out.println("Current students list:");

            // Read and then write each student record row
            while(result.next()) {

                int student_id = result.getInt("student_id");
                String first_name = result.getString("first_name");
                String last_name = result.getString("last_name");
                String email = result.getString("email");
                String enrollment_date = result.getString("enrollment_date");

                System.out.println("ID: " + student_id + ", First name: " + first_name + ", Last name: " + last_name + ", Email: " + email + ", Enrollment date: " + enrollment_date);
            }

            result.close();
            statement.close();
            connection.close();

        } catch (SQLException exception) {
            System.out.println("Invalid SQL query requested");
            exception.printStackTrace();
        }
    }


    // Add a new record to the table
    public static void addStudent(String first_name, String last_name, String email, String enrollment_date) {

        // Prepare SQL query for parameters input
        String SQL = "INSERT INTO " + DBConfig.TABLE + " (first_name, last_name, email, enrollment_date) VALUES (?, ?, ?, ?)";

        try {
            
            Connection connection = DriverManager.getConnection(DBConfig.URL, DBConfig.USER, DBConfig.PASSWORD);
            PreparedStatement statement = connection.prepareStatement(SQL);

            // Input user's paramenters into the prepared query
            statement.setString(1, first_name);
            statement.setString(2, last_name);
            statement.setString(3, email);
            statement.setDate(4, Date.valueOf(enrollment_date));
            statement.executeUpdate();

            statement.close();
            connection.close();
            System.out.println("Student " + first_name + " " + last_name + " added successfully");

        } catch (SQLException exception) {
            System.out.println("Invalid SQL query requested");
            exception.printStackTrace();
        }
    }


    // Update an existing record's email address
    public static void updateStudentEmail(int student_id, String new_email) {

        // Prepare SQL query for parameters input
        String SQL = "UPDATE " + DBConfig.TABLE + " SET email = ? WHERE student_id = ?;";

        try {

            Connection connection = DriverManager.getConnection(DBConfig.URL, DBConfig.USER, DBConfig.PASSWORD);
            PreparedStatement statement = connection.prepareStatement(SQL);

            // Input user's paramenters into the prepared query
            statement.setString(1, new_email);
            statement.setInt(2, student_id);
            int success = statement.executeUpdate();

            statement.close();
            connection.close();
            if (success > 0) System.out.println("Student №" + student_id + " email updated successfully");
            else System.out.println("Student ID was not found");

        } catch (SQLException exception) {
            System.out.println("Invalid SQL query requested");
            exception.printStackTrace();
        }
    }


    // Delete an existing record
    public static void deleteStudent(int student_id) {
        
        // Prepare SQL query for parameter input
        String SQL = "DELETE FROM " + DBConfig.TABLE + " WHERE student_id = ?;";

        try {
            
            Connection connection = DriverManager.getConnection(DBConfig.URL, DBConfig.USER, DBConfig.PASSWORD);
            PreparedStatement statement = connection.prepareStatement(SQL);

            // Input user's paramenter into the prepared query
            statement.setInt(1, student_id);
            int success = statement.executeUpdate();

            statement.close();
            connection.close();
            if (success > 0) System.out.println("Student №" + student_id + " deleted successfully");
            else System.out.println("Student ID was not found");

        } catch (SQLException exception) {
            System.out.println("Invalid SQL query requested");
            exception.printStackTrace();
        }
    }
}