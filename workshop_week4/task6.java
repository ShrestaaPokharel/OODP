package workshop_week4;

import java.util.Scanner;

public class task6 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.print("Enter a number: ");
            int number = sc.nextInt();

            if (number < 0) {
                throw new NegativeNumberException(
                    "Negative numbers are not allowed!"
                );
            }

            System.out.println("Your number is: " + number);

        } catch (NegativeNumberException e) {

            System.out.println(e.getMessage());
        }

        sc.close();
    }
}