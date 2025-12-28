package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import java.util.ArrayList;
import java.util.List;

public class CourseService {
    private ArrayList<Course> courses = new ArrayList<>();
    public void addCourse(Course course) {
        courses.add(course);
        System.out.println("Course added successfully: " + course.getCourseName());
    }
    public void viewAllCourses() {
        if (courses.isEmpty()) {
            System.out.println("No courses available.");
            return;
        }
        for (Course c : courses) {
            System.out.println("ID: " + c.getCourseId() + " | Name: " + c.getCourseName() + " | Active: " + c.isActive());
        }
    }
    public Course findCourseById(int id) {
        for (Course c : courses) {
            if (c.getCourseId() == id) {
                return c;
            }
        }
        return null; 
    }
}
