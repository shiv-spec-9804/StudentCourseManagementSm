package com.airtribe.learntrack.entity;

public class Student extends Person {

    private String batch;
    private boolean active;

    public Student (int id, String firstName, String lastName, String email,String batch){
        super(id,firstName,lastName,email);
        this.batch =batch;
        this.active = true;
    }

    // Constructor Overloading
    public Student(int id, String firstName, String lastName, String batch) {
        this(id, firstName, lastName, null, batch);
    }

    public void setBatch(String batch){
        this.batch = batch;
    }

    public String getBatch(){
        return batch;
    }

   public String getDisplayName(){
        return super.getDisplayName() + "(Batch :" + batch +")";
   }


}
