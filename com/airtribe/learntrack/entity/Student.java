package com.airtribe.learntrack.entity;

public class Student extends person{
    private String batch;
    private boolean active;
    public Student(int id,String firstName,String lastName,String email, String batch, boolean active){
        super(id,firstName,lastName,email);
        this.batch=batch;
        this.active=active;
    }
    public Student(int id,String firstName,String lastName, String batch, boolean active){
        super(id,firstName,lastName,null);
        this.batch=batch;
        this.active=active;
    }
    @Override
    public String getDisplayName(){
        return "Student's Name: "+ super.getDisplayName();
    }
    public void setActive(boolean active){
        this.active=active;
    }
    public int getId(){
        return super.id;
    }

}
