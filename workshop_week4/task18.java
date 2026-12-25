package workshop_week4;

import java.util.Scanner;

public class task18 {

    static void checkAge(int age)
            throws InvalidAgeException {

        if (age < 18) {

            throw new InvalidAgeException(
                "You must be 18 or older!"
            );

        } else {

            System.out.println("You are eligible.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.print("Enter your age: ");

            int age = sc.nextInt();

            checkAge(age);

        } catch (InvalidAgeException e) {

            System.out.println(e.getMessage());
        }

        sc.close();
    }
}