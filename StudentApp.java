package atu.ie;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class StudentApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);            //Creates a Scanner object named sc that reads input from the keyboard (System.in)
        List<Student> studentsList = new ArrayList<>(); //Creates an ArrayList to store Student objects

        System.out.print("Enter number of students: ");
        int totalStudents = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < totalStudents; i++) {
            System.out.println("\n--- Student " + (i + 1) + " ---"); //adds 1 to the value of 'i' when printed

            System.out.print("Enter name: ");
            String name = sc.nextLine();

            String email;                                   //Declares a variable
            while (true) {                                  //This while is checking for duplicate emails.
                System.out.print("Enter email: ");
                email = sc.nextLine().trim().toLowerCase();

                boolean exists = false;
                for (Student s : studentsList) {
                    if (s.getEmail().trim().toLowerCase().equals(email)) {
                        exists = true;
                        break;
                    }
                }

                if (exists) {
                    System.out.println("That email already exists. Please enter a different one.");
                } else {
                    break;
                }
            }

            System.out.print("Enter student ID: ");
            String studentId = sc.nextLine();


            Student student = new Student();        // Creates student and adds to list
            student.setName(name);
            student.setEmail(email);
            student.setStudentId(studentId);

            studentsList.add(student);
        }


        System.out.println("\n Student List: ");    // Print all students
        for (Student s : studentsList) {
            System.out.println("Name: " + s.getName() + " | Email: " + s.getEmail() + " | ID: " + s.getStudentId());
        }

        sc.close();
        //
         //
    }
}
