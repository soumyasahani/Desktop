import java.sql.*;
import java.util.Scanner;

public class StudentDB {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add New Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID or Name");
            System.out.println("4. Update Student Details");
            System.out.println("5. Delete Student");
            System.out.println("6. Display Table Metadata");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    displayMetadata();
                    break;

                case 7:
                    System.out.println("Exiting Program...");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 7);

        sc.close();
    }

    // Add New Student
    static void addStudent() {

        try (Connection con = DBConnection.getConnection()) {

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Course: ");
            String course = sc.nextLine();

            System.out.print("Enter Marks: ");
            double marks = sc.nextDouble();
            sc.nextLine();

            if (name.trim().isEmpty() ||
                age <= 0 ||
                marks < 0 || marks > 100 ||
                !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

                System.out.println("Invalid Student Details!");
                return;
            }

            String sql = "INSERT INTO students "
                       + "(name, email, age, course, marks) "
                       + "VALUES (?, ?, ?, ?, ?)";

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, name);
                ps.setString(2, email);
                ps.setInt(3, age);
                ps.setString(4, course);
                ps.setDouble(5, marks);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Student Added Successfully!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // View All Students
    static void viewStudents() {

        String sql = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            ResultSetMetaData md = rs.getMetaData();
            int columns = md.getColumnCount();

            System.out.println("\n===== STUDENT RECORDS =====");

            for (int i = 1; i <= columns; i++) {
                System.out.printf("%-25s", md.getColumnName(i));
            }

            System.out.println();

            while (rs.next()) {

                for (int i = 1; i <= columns; i++) {
                    System.out.printf("%-25s", rs.getString(i));
                }

                System.out.println();
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Search Student by ID or Name
    static void searchStudent() {

        System.out.println("\n1. Search by ID");
        System.out.println("2. Search by Name");
        System.out.print("Enter your choice: ");

        int choice = sc.nextInt();
        sc.nextLine();

        String sql;

        if (choice == 1) {

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            sql = "SELECT * FROM students WHERE id = ?";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, id);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {
                        displayStudent(rs);
                    } else {
                        System.out.println("Student Not Found!");
                    }
                }

            } catch (SQLException e) {
                System.out.println("Error: " + e.getMessage());
            }

        } else if (choice == 2) {

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            sql = "SELECT * FROM students WHERE name LIKE ?";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, "%" + name + "%");

                try (ResultSet rs = ps.executeQuery()) {

                    boolean found = false;

                    while (rs.next()) {
                        displayStudent(rs);
                        found = true;
                    }

                    if (!found) {
                        System.out.println("Student Not Found!");
                    }
                }

            } catch (SQLException e) {
                System.out.println("Error: " + e.getMessage());
            }

        } else {
            System.out.println("Invalid Choice!");
        }
    }

    // Display Student Details
    static void displayStudent(ResultSet rs) throws SQLException {

        System.out.println("\nStudent ID: " + rs.getInt("id"));
        System.out.println("Name: " + rs.getString("name"));
        System.out.println("Email: " + rs.getString("email"));
        System.out.println("Age: " + rs.getInt("age"));
        System.out.println("Course: " + rs.getString("course"));
        System.out.println("Marks: " + rs.getDouble("marks"));
    }

    // Update Student Details
    static void updateStudent() {

        try (Connection con = DBConnection.getConnection()) {

            System.out.print("Enter Student ID to Update: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter New Course: ");
            String course = sc.nextLine();

            System.out.print("Enter New Marks: ");
            double marks = sc.nextDouble();
            sc.nextLine();

            if (course.trim().isEmpty() ||
                marks < 0 || marks > 100) {

                System.out.println("Invalid Details!");
                return;
            }

            String sql = "UPDATE students SET course = ?, marks = ? "
                       + "WHERE id = ?";

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, course);
                ps.setDouble(2, marks);
                ps.setInt(3, id);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Student Updated Successfully!");
                } else {
                    System.out.println("Student Not Found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Delete Student
    static void deleteStudent() {

        try (Connection con = DBConnection.getConnection()) {

            System.out.print("Enter Student ID to Delete: ");
            int id = sc.nextInt();
            sc.nextLine();

            String sql = "DELETE FROM students WHERE id = ?";

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, id);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Student Deleted Successfully!");
                } else {
                    System.out.println("Student Not Found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Display Table Metadata
    static void displayMetadata() {

        String sql = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            ResultSetMetaData md = rs.getMetaData();

            int columns = md.getColumnCount();

            System.out.println("\n===== TABLE METADATA =====");

            for (int i = 1; i <= columns; i++) {

                System.out.println(
                    md.getColumnName(i) + " - " +
                    md.getColumnTypeName(i));
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}