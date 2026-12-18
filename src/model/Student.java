
package model;

public class Student {

    private String name;
    private int rollNumber;
    private int[] marks;

    // Constructor
    public Student(String name, int rollNumber, int[] marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    // Get student name
    public String getName() {
        return name;
    }

    // Get roll number
    public int getRollNumber() {
        return rollNumber;
    }

    // Get subject marks
    public int[] getMarks() {
        return marks;
    }
}
