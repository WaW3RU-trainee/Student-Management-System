package studentmanagementsystem;

import java.util.Scanner;
import java.util.ArrayList;

// 1. ABSTRACTION
abstract class Person {
    protected String name;
    public abstract void displayDetails();
}

// 2. INHERITANCE
class Student extends Person {
    private int studentId;
    private String course;
    private int marks;

    public Student(int studentId, String name, String course, int marks) {
        this.studentId = studentId;
        this.name = name;
        this.course = course;
        this.marks = marks;
    }

    public String getGrade() {
        if (marks >= 70) return "A";
        else if (marks >= 60) return "B";
        else if (marks >= 50) return "C";
        else return "Fail";
    }

    @Override
    public void displayDetails() {
        // Formatting the output for a cleaner look in the NetBeans console
        System.out.printf("ID: %-5d | Name: %-15s | Course: %-15s | Marks: %-3d | Grade: %s%n", 
                          studentId, name, course, marks, getGrade());
    }
}

public class StudentManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> studentList = new ArrayList<>();

        // --- PRE-ADDED STUDENTS (Hard-coded) ---
        studentList.add(new Student(101, "Morris Maina", "Financial Accounting", 85));
        studentList.add(new Student(102, "Cynthia Wanjiru", "Computer Software Applications", 58));
        studentList.add(new Student(103, "Brian Macharia", "Communication Skills", 72));
        studentList.add(new Student(104, "Alvin Kimani", "Data Structures And Algorithms", 45));

        System.out.println("System initialized with " + studentList.size() + " records.");
        
        // --- ADDING NEW STUDENTS MANUALLY ---
        System.out.print("How many additional students would you like to register? ");
        int count = sc.nextInt();
        sc.nextLine(); // Clear buffer

        for (int i = 0; i < count; i++) {
            System.out.println("\n--- Registering Student #" + (i + 1) + " ---");
            
            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            sc.nextLine(); 

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Course: ");
            String course = sc.nextLine();

            System.out.print("Enter Marks: ");
            int marks = sc.nextInt();

            studentList.add(new Student(id, name, course, marks));
        }

        // --- FINAL DISPLAY ---
        System.out.println("\n========================== ALL STUDENT RECORDS ==========================");
        for (Student s : studentList) {
            s.displayDetails();
        }
        System.out.println("=========================================================================");
        
        sc.close();
    }
}
