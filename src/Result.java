/**
 * Purpose: Stores marks and calculates student grades.
 * Author: Your Name
 * Date: 03 December 2026
 */

public class Result {

    int programming;
    int mathematics;
    int English;

    /**
     * Stores marks of three subjects.
     */
    public Result(int programming, int mathematics, int English) {
        this.programming = programming;
        this.mathematics = mathematics;
        this.English = English;
    }

    /**
     * Calculates average marks.
     */
    public double calculateAverage() {
        return (programming + mathematics + English) / 3.0;
    }

    /**
     * Calculates grade according to average marks.
     */
    public String calculateGrade() {

        double average = calculateAverage();

        if (average >= 80) {
            return "A";
        } else if (average >= 70) {
            return "B";
        } else if (average >= 60) {
            return "C";
        } else {
            return "D";
        }
    }

    /**
     * Displays marks and grade.
     */
    public void displayResult() {

        System.out.println("Programming: " + programming + "/100");
        System.out.println("Mathematics: " + mathematics + "/100");
        System.out.println("English: " + English + "/100");

        System.out.printf("Average: %.2f%%%n", calculateAverage());

        System.out.println("Grade: " + calculateGrade());
    }
}