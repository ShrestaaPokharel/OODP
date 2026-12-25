package workshop_week4;

public class task14 {

    public static void main(String[] args) {

        try {

            int numbers[] = {10, 20, 30};

            int result = 10 / 0;

            System.out.println(numbers[5]);

        } catch (ArithmeticException | ArrayIndexOutOfBoundsException e) {

            System.out.println("Exception occurred: " + e);
        }
    }
}