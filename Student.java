//package com.student.result;
import java.io.Serializable;

public class Student implements Serializable {
    private int rollNo;
    private String name;
    private int marks;

    public Student(int rollNo, String name, int marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    public int getRollNo() { return rollNo; }
    public String getName() { return name; }
    public int getMarks() { return marks; }

    public void setMarks(int marks) {
        this.marks = marks;
    }

    public String getGrade() {
        if (marks >= 90) return "A";
        else if (marks >= 75) return "B";
        else if (marks >= 60) return "C";
        else return "D";
    }

    public String toString() {
        return rollNo + " | " + name + " | " + marks + " | Grade: " + getGrade();
    }
}
