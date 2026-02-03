package org.example;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;

public class Student {
    private String firstName;
    private String lastName;
    private int age;
    private boolean feesPaid;
    List<Integer> allMarks = new ArrayList<>();

    @JsonCreator
    Student(@JsonProperty("firstName") String firstName, @JsonProperty("lastName") String lastName, @JsonProperty("age") int age, @JsonProperty("feesPaid") boolean feesPaid, @JsonProperty("allMarks") List<Integer> allMarks) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.feesPaid = feesPaid;
        this.allMarks = allMarks;
    }
    
    public String getFirstName() {
        return firstName;
    }
    
    public String getLastName() {
        return lastName;
    }
    
    public int getAge() {
        return age;
    }
    
    public boolean isFeesPaid() {
        return feesPaid;
    }

    public List<Integer> getAllMarks() {
        return new ArrayList<>(allMarks);
    }

    @Override
    public String toString() {
        return "Student{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", age=" + age +
                ", feesPaid=" + feesPaid +
                ", allMarks=" + allMarks +
                '}';
    }
}
