package sms;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Student s = new Student();

        while (true) {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    s.addStudent();
                    break;
                case 2:
                    s.viewStudents();
                    break;
                case 3:
                    s.searchStudent();
                    break;
                case 4:
                    s.updateStudent();
                    break;
                case 5:
                    s.deleteStudent();
                    break;
                case 6:
                    System.exit(0);
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
