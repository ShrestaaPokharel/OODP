package workshop_week4;

import java.io.FileReader;
import java.io.IOException;

public class task5 {


    public static void main(String[] args) {

        // Checked Exception
        try {
            FileReader file = new FileReader("test.txt");

            System.out.println("File opened successfully");

            file.close();

        } catch (IOException e) {

            System.out.println("Checked Exception: File not found");
        }

        // Unchecked Exception
        try {
            int result = 10 / 0;

        } catch (ArithmeticException e) {

            System.out.println("Unchecked Exception: Cannot divide by zero");
        }
    }
}