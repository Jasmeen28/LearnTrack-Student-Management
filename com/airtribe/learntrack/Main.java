package com.airtribe.learntrack;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.entity.*;
import com.airtribe.learntrack.service.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        StudentService studentService=new StudentService();
        CourseService courseService = new CourseService();
        EnrollmentService enrollmentService = new EnrollmentService();
        Scanner sc=new Scanner(System.in);
        boolean running=true;
        System.out.println("Welcome to LearnTrack System");
        while(running){
            System.out.println("1. Student Management");
            System.out.println("2. Course Management");
            System.out.println("3. Enrollment Management");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            try {
                int mainChoice = Integer.parseInt(sc.nextLine());

                switch (mainChoice) {
                    case 1: // Student Sub-Menu
                        StudentMenu(sc, studentService);
                        break;
                    case 2: // Course Sub-Menu
                        handleCourseMenu(sc, courseService);
                        break;
                    case 3: // Enrollment Sub-Menu
                        handleEnrollmentMenu(sc, enrollmentService);
                        break;
                    case 4:
                        running = false;
                        System.out.println("Exiting system. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid option! [cite: 154]");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number! [cite: 168, 169]");
            }
        }
        sc.close();
    }

    

        private static void StudentMenu(Scanner sc, StudentService studentService){
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Deactivate Student");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            try{
                int option=Integer.parseInt(sc.nextLine());
                switch (option) {
                    case 1:
                        System.out.print("Enter First Name: ");
                        String fname = sc.nextLine();
                        System.out.print("Enter Last Name: ");
                        String lname = sc.nextLine();
                        System.out.print("Enter Batch: ");
                        String batch = sc.nextLine();
                        int id = IdGenerator.getNextStudentId();
                        System.out.print("Enter Email: ");
                        String email = sc.nextLine();
                        Student newStudent = new Student(id, fname, lname, email,batch,true);
                        studentService.addStudent(newStudent);  
                        break;
                    case 2:
                        studentService.listStudents();
                    case 3:
                        System.out.print("Enter Student ID to deactivate: ");
                        int sid = Integer.parseInt(sc.nextLine());
                        studentService.deactivateStudent(sid);
                        break;
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            }
            catch(Exception e){
                System.out.println("Error: "+ e.getMessage());
        }       
}
private static void handleCourseMenu(Scanner sc, CourseService service) {
        System.out.println("\n1. Add Course\n2. View All Courses \n3. Exit");
        int choice = Integer.parseInt(sc.nextLine());
        if (choice == 1) {
            System.out.print("Course Name: "); String name = sc.nextLine();
            System.out.print("Description: "); String desc = sc.nextLine();
            System.out.print("Duration (weeks): "); int weeks = Integer.parseInt(sc.nextLine());
            
            int id = IdGenerator.getNextCourseId(); 
            Course c = new Course(id, name, desc, weeks);
            service.addCourse(c);
        } else if(choice == 2) {
            service.viewAllCourses();
        }
        else if(choice==3){
            return;
        }
        else {
            System.out.println("Invalid option. Please try again.");
        }
}
private static void handleEnrollmentMenu(Scanner sc, EnrollmentService service) {
        System.out.println("\n1. Enroll Student in Course\n2. View Enrollments\n3. Exit");
        int choice = Integer.parseInt(sc.nextLine());
        if (choice == 1) {
            System.out.print("Enter Student ID: "); int sId = Integer.parseInt(sc.nextLine());
            System.out.print("Enter Course ID: "); int cId = Integer.parseInt(sc.nextLine());
            
            int enrollId = IdGenerator.getNextEnrollmentId();
            service.enrollStudent(enrollId, sId, cId); 
        } else if(choice == 2) {
            System.out.print("Enter Student ID: "); int sId = Integer.parseInt(sc.nextLine());
            service.viewEnrollmentsByStudent(sId); 
        }
        else if(choice==3){
            return;
        }
        else {
            System.out.println("Invalid option. Please try again.");
        }
}
}


