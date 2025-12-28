package com.airtribe.learntrack.service;
import com.airtribe.learntrack.entity.Student;
import java.util.*;
public class StudentService {
    private ArrayList<Student> students =new ArrayList<>();
    public void addStudent(Student student){
        students.add(student);
        System.out.println("Studet added: "+ student.getDisplayName());
    }
    public void listStudents(){
        if(students.isEmpty()){
            System.out.println("No students found.");
            return;
        }
        for(Student s: students){
            System.out.println(s);
        }
    }
    public Student findStudentById(int id){
        for(Student s: students){
            if(s.getId()==id){
                return s;
            }
        }
        return null;
    }
    public void deactivateStudent(int id){
        Student s=findStudentById(id);
        if(s!=null){
            s.setActive(false);
            System.out.println("Student deactivated: "+ s.getDisplayName());
        }
        else{
            System.out.println("Student not found");
        }
    }
}
