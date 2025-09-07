
package studentdpapp;

import java.sql.*;
import java.util.Scanner;

public class StudentDatabaseApp {

    // Insert student
    public static void insertStudent(String name, int age, String grade) {
        String sql = "INSERT INTO students (name, age, grade) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.setInt(2, age);
            pstmt.setString(3, grade);
            pstmt.executeUpdate();
            System.out.println("✅ Student inserted successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // View all students
    public static void viewStudents() {
        String sql = "SELECT * FROM students";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            System.out.println("ID | Name | Age | Grade");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getInt("age") + " | " +
                        rs.getString("grade"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Update student grade
    public static void updateStudent(int id, String newGrade) {
        String sql = "UPDATE students SET grade = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, newGrade);
            pstmt.setInt(2, id);
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Student updated successfully!");
            } else {
                System.out.println("⚠️ Student not found.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Delete student
    public static void deleteStudent(int id) {
        String sql = "DELETE FROM students WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Student deleted successfully!");
            } else {
                System.out.println("⚠️ Student not found.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Main menu
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== Student Database Menu =====");
            System.out.println("1. Insert Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            String choiceStr = sc.nextLine();
            int choice;
            try {
                choice = Integer.parseInt(choiceStr);
            } catch (NumberFormatException e) {
                System.out.println("⚠️ Invalid input! Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    int age;
                    while (true) {
                        System.out.print("Enter age: ");
                        String ageStr = sc.nextLine();
                        try {
                            age = Integer.parseInt(ageStr);
                            break;
                        } catch (NumberFormatException e) {
                            System.out.println("⚠️ Invalid age! Please enter a number.");
                        }
                    }

                    System.out.print("Enter grade: ");
                    String grade = sc.nextLine();

                    insertStudent(name, age, grade);
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    int idToUpdate;
                    while (true) {
                        System.out.print("Enter student ID to update: ");
                        String idStr = sc.nextLine();
                        try {
                            idToUpdate = Integer.parseInt(idStr);
                            break;
                        } catch (NumberFormatException e) {
                            System.out.println("⚠️ Invalid ID! Please enter a number.");
                        }
                    }

                    System.out.print("Enter new grade: ");
                    String newGrade = sc.nextLine();
                    updateStudent(idToUpdate, newGrade);
                    break;

                case 4:
                    int idToDelete;
                    while (true) {
                        System.out.print("Enter student ID to delete: ");
                        String idStr = sc.nextLine();
                        try {
                            idToDelete = Integer.parseInt(idStr);
                            break;
                        } catch (NumberFormatException e) {
                            System.out.println("⚠️ Invalid ID! Please enter a number.");
                        }
                    }

                    deleteStudent(idToDelete);
                    break;

                case 5:
                    System.out.println("👋 Exiting program...");
                    return;

                default:
                    System.out.println("⚠️ Invalid choice, try again.");
            }
        }

    }
}
