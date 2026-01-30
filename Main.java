//package com.student.result;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();

        Object data = FileUtil.load();
        if (data != null) {
            service = (StudentService) data;
        }

        while (true) {
            System.out.println("\n1.Add 2.View 3.Search 4.Delete 5.Exit");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Roll No: ");
                    int r = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Name: ");
                    String n = sc.nextLine();
                    System.out.print("Marks: ");
                    int m = sc.nextInt();
                    service.addStudent(new Student(r, n, m));
                    FileUtil.save(service);
                    break;

                case 2:
                    service.displayAll();
                    break;

                case 3:
                    System.out.print("Enter Roll No: ");
                    Student s = service.search(sc.nextInt());
                    System.out.println(s != null ? s : "Not found");
                    break;

                case 4:
                    System.out.print("Enter Roll No: ");
                    System.out.println(
                            service.delete(sc.nextInt()) ? "Deleted" : "Not found"
                    );
                    FileUtil.save(service);
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }
}
