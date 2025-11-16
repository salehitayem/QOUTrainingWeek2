package model;

public class Course {
    private final String number;
    private final String name;

    public Course(String number, String name) {
        this.number = number;
        this.name = name;
    }

    public String getNumber() {return number;}
    public String getName() {return name;}
}
