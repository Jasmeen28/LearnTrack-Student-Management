package com.airtribe.learntrack.entity;

public class Course {
    private int courseId;
    private String courseName;
    private String description;
    private int durationInWeeks;
    private boolean active;
    public Course(int id, String courseName, String description, int durationInWeeks) {
        this.courseId = id;
        this.courseName = courseName;
        this.description = description;
        this.durationInWeeks = durationInWeeks;
        this.active = true;
    }
    public int getCourseId() {
        return courseId;
    }
    public String getCourseName() {
        return courseName;
    }
    public void setActive(boolean active) {
        this.active = active;
    }
    public boolean isActive() {
        return active;
    }

}
