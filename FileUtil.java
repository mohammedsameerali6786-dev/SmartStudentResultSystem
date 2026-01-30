//package com.student.result;
import java.io.*;

public class FileUtil {
    private static final String FILE_NAME = "students.dat";

    public static void save(Object obj) {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(obj);
        } catch (IOException e) {
            System.out.println("Error saving data");
        }
    }

    public static Object load() {
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            return ois.readObject();
        } catch (Exception e) {
            return null;
        }
    }
}
