package sms;

import java.sql.*;
import java.util.Scanner;

public class Student {

    Scanner sc = new Scanner(System.in);

    // 🎓 Grade Calculation
    public String calculateGrade(int marks) {
        if (marks >= 90) return "A";
        else if (marks >= 75) return "B";
        else if (marks >= 50) return "C";
        else return "F";
    }

    // ➕ Add Student
    public void addStudent() {
        try {
            Connection con = DBConnection.getConnection();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Department: ");
            String dept = sc.nextLine();

            System.out.print("Enter Marks: ");
            int marks = sc.nextInt();
            sc.nextLine();

            String grade = calculateGrade(marks);

            String query =
                "INSERT INTO students(name,department,marks,grade) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, name);
            ps.setString(2, dept);
            ps.setInt(3, marks);
            ps.setString(4, grade);

            ps.executeUpdate();

            System.out.println("Student Added");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // 📋 View Students
    public void viewStudents() {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM students";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            System.out.println("\n--- Student Records ---");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("department") + " | " +
                    rs.getInt("marks") + " | " +
                    rs.getString("grade")
                );
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // 🔍 Search Student
    public void searchStudent() {
        try {
            Connection con = DBConnection.getConnection();

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();

            String query = "SELECT * FROM students WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println(
                    rs.getInt("id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("department") + " | " +
                    rs.getInt("marks") + " | " +
                    rs.getString("grade")
                );
            } else {
                System.out.println(" Student Not Found");
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // ✏️ Update Student
    public void updateStudent() {
        try {
            Connection con = DBConnection.getConnection();

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();

            System.out.print("Enter New Marks: ");
            int marks = sc.nextInt();
            sc.nextLine();

            String grade = calculateGrade(marks);

            String query =
                "UPDATE students SET marks=?, grade=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, marks);
            ps.setString(2, grade);
            ps.setInt(3, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Updated Successfully");
            else
                System.out.println("Student Not Found");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // 🗑️ Delete Student
    public void deleteStudent() {
        try {
            Connection con = DBConnection.getConnection();

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();

            String query = "DELETE FROM students WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println(" Deleted Successfully");
            else
                System.out.println("Student Not Found");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}