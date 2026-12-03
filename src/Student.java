/**
 * Purpose: Stores student information.
 * Author: Your Name
 * Date: 03 December 2026
 */

public class Student {

    int id;
    String name;
    Result result;

    /**
     * Creates a student.
     */
    public Student(int id, String name, Result result) {
        this.id = id;
        this.name = name;
        this.result = result;
    }

    /**
     * Displays student information and result.
     */
    public void displayStudent() {

        System.out.println("\n===== STUDENT RESULT =====");

        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);

        result.displayResult();
    }
}
//C:\Users\gujra\.jdks\bin\javadoc.exe