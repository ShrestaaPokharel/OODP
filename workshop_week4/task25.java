package workshop_week4;

import java.io.IOException;

public class task25 {

    static void checkNumber(int number) throws IOException {

        if (number < 0) {

            throw new IOException("Negative number entered!");
        }

        System.out.println("Valid number: " + number);
    }

    public static void main(String[] args) {

        try {

            checkNumber(-10);

        } catch (IOException e) {

            System.out.println("Exception handled: " + e.getMessage());
        }
    }
}