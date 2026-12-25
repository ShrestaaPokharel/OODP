package workshop_week4;

public class task17 {

    static void checkNumber(int number)
            throws MyCheckedException {

        if (number < 0) {

            throw new MyCheckedException(
                "Negative number is not allowed"
            );
        }

        System.out.println("Positive number: " + number);
    }

    public static void main(String[] args) {

        // Checked exception
        try {

            checkNumber(-5);

        } catch (MyCheckedException e) {

            System.out.println("Checked: " + e.getMessage());
        }

        // Unchecked exception
        try {

            int result = 10 / 0;

        } catch (ArithmeticException e) {

            System.out.println("Unchecked: Division by zero");
        }
    }
}
