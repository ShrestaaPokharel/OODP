package workshop_week4;

import java.util.Scanner;

public class task23 {

    static void checkStudent(int age, int marks)
            throws InvalidAgeException, InvalidMarksException {

        if (age < 18) {

            throw new InvalidAgeException("Age must be 18 or above!");

        }

        if (marks < 0 || marks > 100) {

            throw new InvalidMarksException("Invalid marks entered!");

        }

        System.out.println("Student details are valid.");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.print("Enter age: ");
            int age = sc.nextInt();

            System.out.print("Enter marks: ");
            int marks = sc.nextInt();

            checkStudent(age, marks);

        } catch (InvalidAgeException e) {

            System.out.println("Age Error: " + e.getMessage());

        } catch (InvalidMarksException e) {

            System.out.println("Marks Error: " + e.getMessage());
        }

        sc.close();
    }
}