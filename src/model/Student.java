package model;

import java.util.HashMap;
import java.util.Map;

public class Student {
    private final int id;
    private final String name;
    private final Map<String, Double> grades = new HashMap<>();


    //constructor
    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
    //getters
    public int getId(){return id;}
    public String getName(){return name;}
    public Map<String, Double> getGrades() { return grades;}

    //setter for grades
    public void setGrade(String number, double grade){
        grades.put(number,grade);
    }
}
