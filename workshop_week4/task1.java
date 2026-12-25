package workshop_week4;

public class task1 {

    public static void main(String[] args) {

        // Example of Exception
        try {
            int a = 10;
            int b = 0;

            int result = a / b;

            System.out.println("Result: " + result);

        } catch (ArithmeticException e) {

            System.out.println("Exception occurred: " + e);
        }

        // Example of Error
        try {
            causeError();

        } catch (StackOverflowError e) {

            System.out.println("Error occurred: " + e);
        }
    }

    static void causeError() {
        causeError();
    }
}