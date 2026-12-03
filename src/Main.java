/**
 * Purpose: Searches for four predefined student results.
 * Author: Your Name
 * Date: 03 December 2026
 */

import java.util.Scanner;

public class Main {

    /**
     * Starts the student result search program.
     */
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Four students with predefined results

        Student[] students = {

                new Student(1, "Ali",
                        new Result(90, 85, 88)),

                new Student(2, "Hassan",
                        new Result(75, 72, 78)),

                new Student(3, "Hussnain",
                        new Result(65, 62, 68)),

                new Student(4, "Awais",
                        new Result(55, 52, 58))
        };

        System.out.println("===== STUDENT RESULT SEARCH =====");

        System.out.print("Enter Student ID: ");

        int searchId = input.nextInt();

        boolean found = false;

        // Search student by ID

        for (Student student : students) {

            if (student.id == searchId) {

                student.displayStudent();

                found = true;

                break;
            }
        }

        if (!found) {
            System.out.println("Student ID not found!");
        }

        input.close();
    }
}