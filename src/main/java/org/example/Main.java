package org.example;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static Scanner sc = new Scanner(System.in);
    static StudentDAO dao = new StudentDAO();

    static void createStudent(){
        System.out.print("Enter Student ID: " + Colors.BG_BLUE);
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Student Name: " + Colors.BG_BLUE);
        String name = sc.nextLine();
        System.out.print("Enter Student Department: " + Colors.BG_BLUE);
        String department = sc.nextLine();

        Student student = new Student(id,name,department);
        if(dao.createStudent(student)){
            System.out.println("Student is created successfully!" + Colors.BG_GREEN);
        }
        else{
            System.out.println("Student creation failed!" + Colors.BG_RED);
        }
    }

    static void viewStudent() {
        List<Student> students = dao.viewStudent();
        if(students.isEmpty()){
            System.out.println("No Student record is found!" + Colors.BG_RED);
        }
        else{
            for(Student student : students){
                System.out.println(student);
            }
        }
    }

    static void searchStudent(){
        System.out.print("Enter Student ID to search: " + Colors.BG_BLUE);
        int id = sc.nextInt();
        sc.nextLine();

        Student student = dao.searchStudent(id);
        if(student != null){
            System.out.println("Student Details!" + Colors.BG_BLUE);
            System.out.println(student);
        }
        else{
            System.out.println("Student Data is Not Found!" + Colors.BG_RED);
        }
    }

    static void updateStudent(){
        System.out.print("Enter Student ID to update: " + Colors.BG_BLUE);
        int id = sc.nextInt();
        sc.nextLine();

        Student student = dao.searchStudent(id);
        if(student != null) {
            System.out.println("Existing Student Details" + Colors.BG_BLUE);
            System.out.println(student);
            System.out.print("Enter the Updated Student Name: " + Colors.BG_BLUE);
            String updatedName = sc.nextLine();
            System.out.print("Enter the Updated Student Department: " + Colors.BG_BLUE);
            String updatedDepartment = sc.nextLine();

            Student updatedStudent = new Student(id,updatedName,updatedDepartment);
            if(dao.updateStudent(updatedStudent)) {
                System.out.println("Student data updated successfully!" + Colors.BG_GREEN);
            }
            else {
                System.out.println("Student update failed!" + Colors.BG_RED);
            }
        }
        else{
            System.out.println("Student Data is Not Found!" + Colors.BG_RED);
        }
    }

    static void deleteStudent() {
        System.out.print("Enter Student ID to delete: " + Colors.BG_BLUE);
        int id = sc.nextInt();
        sc.nextLine();

        Student student = dao.searchStudent(id);
        if(student != null) {
            System.out.println("Student Details!" + Colors.BG_BLUE);
            System.out.println(student);
            System.out.print("Are you want to delete (yes/no): " + Colors.BG_YELLOW);
            String confirmation = sc.nextLine();
            if(confirmation.equalsIgnoreCase("yes")) {
                if(dao.deleteStudent(id)) {
                    System.out.println("Student deleted successfully!" + Colors.BG_GREEN);
                }
                else {
                    System.out.println("Student deletion failed!" + Colors.BG_RED);
                }
            }
            else {
                System.out.println("Deletion Cancelled!" + Colors.BG_RED);
            }
        }
        else{
            System.out.println("Student Not Found!" + Colors.BG_RED);
        }
    }

    static void exitStudent() {
        System.out.println("Existing from Student Management System!" + Colors.BG_BLUE);
    }

    static void main()  {

        int choice;
        boolean isComplete = false;
        System.out.println("Connecting to MySQL... " + Colors.BG_BLUE);
        try(var con = DBConnection.getConnection()) {
            System.out.println("Database connected successfully!" + Colors.BG_GREEN);
        }
        catch(SQLException e) {
            System.out.println("Database connection failed!" + Colors.BG_RED);
            System.out.println(e.getMessage());
            sc.close();
            return;
        }
        do {
            System.out.println("======= STUDENT MANAGEMENT SYSTEM =======" + Colors.BG_PURPLE);
            System.out.println("1.Insert");
            System.out.println("2.View");
            System.out.println("3.Search");
            System.out.println("4.Update");
            System.out.println("5.Delete");
            System.out.println("6.Exit");
            System.out.print("Enter the choice: ");
            while (!sc.hasNextInt()) {
                System.out.print("Enter a valid number: " + Colors.BG_RED);
                sc.nextLine();
            }
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1 -> createStudent();
                case 2 -> viewStudent();
                case 3 -> searchStudent();
                case 4 -> updateStudent();
                case 5 -> deleteStudent();
                case 6 -> {
                    exitStudent();
                    isComplete = true;
                }
                default -> System.out.println("Invalid choice! Please select (1-6)" + Colors.BG_RED);
            }
        } while (!isComplete);
        System.out.println("======= Thanks for visiting =======" + Colors.BG_PURPLE);
        sc.close();
    }
}
