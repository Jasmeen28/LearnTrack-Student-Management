package com.airtribe.learntrack.service;
import com.airtribe.learntrack.entity.Enrollment;
import java.util.*;
public class EnrollmentService {
    private ArrayList<Enrollment> enrollments =new ArrayList<>();
    public void enrollStudent(int enrollId,int studentId, int courseId){
        Enrollment enrollment=new Enrollment(enrollId,studentId,courseId);
        enrollments.add(enrollment);
        System.out.println("Enrollment successful: Enrollment ID "+ enrollId);
    }
    public void viewEnrollmentsByStudent(int studentId){
        boolean found=false;
        for(Enrollment e: enrollments){
            if(e.getEId()==studentId){
                System.out.println(e);
                found=true;
            }
        }
        if(!found){
            System.out.println("No enrollments found for Student ID: "+ studentId);
        }
    }


}
