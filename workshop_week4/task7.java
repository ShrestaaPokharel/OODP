package workshop_week4;

public class task7 {

    public static void main(String[] args) {

        try {

            int a = 10;
            int b = 0;

            int result = a / b;

            int numbers[] = {10, 20, 30};
            System.out.println(numbers[5]);

        } catch (ArithmeticException e) {

            System.out.println("Arithmetic Exception handled");

        } catch (ArrayIndexOutOfBoundsException e) {

            System.out.println("Array Index Exception handled");

        } catch (Exception e) {

            System.out.println("General Exception handled");
        }
    }
}