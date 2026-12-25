package workshop_week4;

import java.util.Scanner;

public class task9 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.print("Enter your age: ");
            int age = sc.nextInt();

            if (age < 0) {

                throw new IllegalArgumentException(
                    "Age cannot be negative!"
                );
            }

            System.out.println("Your age is: " + age);

        } catch (IllegalArgumentException e) {

            System.out.println("Invalid Input: " + e.getMessage());
        }

        sc.close();
    }
}
