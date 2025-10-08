package atu.ie;

import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class StudentApp {
    public static void main(String[] args) {
        int count = 0;
        Scanner sc = new Scanner(System.in);
        List<Student> studentsLists = new ArrayList<Student>();
        Student student1 = new Student();

        System.out.println("Please enter the amount of students: ");
        int totalStudents = sc.nextInt();
        sc.nextLine();
        while (count < totalStudents)
        {

            // 1.Prompt for details
            System.out.println("Please enter students name: ");
            String name = sc.nextLine();
            System.out.println("Please enter students email");
            String email = sc.nextLine();
            System.out.println("Please enter students id");
            String studentId = sc.nextLine();
            student1 = new Student();
            student1.setName(name);
            student1.setEmail(email);
            student1.setStudentId(studentId);
            studentsLists.add(student1);
            count++;
        }
        // 2.Create a default student with no details
        student1 = new Student();
        //How do you populate the student

        for(Student student : studentsLists){
            System.out.println("Name:" + student.getName() + " Email: " + student.getEmail() +  " StudentId: " + student.getStudentId());
        }
        //For the second student repeat the three steps

        // 3.Populating the first object

    }
}