package org.example;

import java.util.ArrayList;
import java.util.List;

public class Student {
    private String firstName;
    private String lastName;
    private int age;
    private boolean feesPaid;
    List<Integer> allMarks = new ArrayList<>();

    Student(String firstName, String lastName, int age, boolean feesPaid, List<Integer> allMarks) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.feesPaid = feesPaid;
        this.allMarks = allMarks;
    }
    
    public String getFirstName() {
        return firstName;
    }
    
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    
    public String getLastName() {
        return lastName;
    }
    
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    
    public int getAge() {
        return age;
    }
    
    public void setAge(int age) {
        this.age = age;
    }
    
    public boolean isFeesPaid() {
        return feesPaid;
    }

    public void setFeesPaid(boolean feesPaid) {
        this.feesPaid = feesPaid;
    }
    
    public List<Integer> getAllMarks() {
        return new ArrayList<>(allMarks);
    }
    
    public void setAllMarks(List<Integer> allMarks) {
        this.allMarks = allMarks;
    }
}
