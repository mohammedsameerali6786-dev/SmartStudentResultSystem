//package com.student.result;
import java.util.ArrayList;
import java.util.Iterator;

public class StudentService {
    private ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student s) {
        students.add(s);
    }

    public void displayAll() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        students.forEach(System.out::println);
    }

    public Student search(int rollNo) {
        for (Student s : students) {
            if (s.getRollNo() == rollNo)
                return s;
        }
        return null;
    }

    public boolean delete(int rollNo) {
        Iterator<Student> itr = students.iterator();
        while (itr.hasNext()) {
            if (itr.next().getRollNo() == rollNo) {
                itr.remove();
                return true;
            }
        }
        return false;
    }
}
