package com.airtribe.learntrack.entity;

public class Person {
    protected int id;
    protected String firstName;
    protected String lastName;
    protected String email;

    public Person() {
        System.out.println("This is Default constructor");
    }

    public Person(int id,String firstName,String lastName,String email){
        this.id = id;
        this.firstName =firstName;
        this.lastName = lastName;
        this.email =email;
    }

    public void setId(int id){
        this.id=id;
    }

    public int getId(){
        return id;
    }

    public String getDisplayName(){
        return firstName + " "+ lastName;
    }

}
