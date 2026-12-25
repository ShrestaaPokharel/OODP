package workshop_week4;

import java.util.Scanner;
import java.util.InputMismatchException;

public class task19 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.print("Enter your age: ");

            int age = sc.nextInt();

            System.out.println("Your age is: " + age);

        } catch (InputMismatchException e) {

            System.out.println("Invalid input! Please enter a number.");

        } finally {

            sc.close();
        }
    }
}