package workshop_week4;

public class task8 {


    public static void main(String[] args) {

        try {

            System.out.println("Outer try block started");

            try {

                int result = 10 / 0;

            } catch (ArithmeticException e) {

                System.out.println("Inner catch: Division by zero");
            }

            int numbers[] = {10, 20, 30};

            System.out.println(numbers[5]);

        } catch (ArrayIndexOutOfBoundsException e) {

            System.out.println("Outer catch: Invalid array index");
        }

        System.out.println("Program completed");
    }
}