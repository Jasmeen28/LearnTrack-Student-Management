package com.airtribe.learntrack.entity;

public class person {
    public int id;
    private String firstName;
    private String lastName;
    private String email;
    public person(int id, String firstName, String lastName, String email){
        this.id=id;
        this.firstName=firstName;
        this.lastName=lastName;
        this.email=email;
    }
    public String getDisplayName(){
        return firstName + " " + lastName;
    }

}
