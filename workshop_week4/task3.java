package workshop_week4;

public class task3 {

    public static void main(String[] args) {

        try {
            int result = 10 / 0;

        } catch (ArithmeticException e) {
            System.out.println("Arithmetic Exception caught");
        }

        try {
            String name = null;
            System.out.println(name.length());

        } catch (NullPointerException e) {
            System.out.println("Null Pointer Exception caught");
        }

        try {
            int numbers[] = {10, 20, 30};
            System.out.println(numbers[5]);

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array Index Exception caught");
        }
    }
}

/*
Exception Hierarchy:

Object
   |
Throwable
   |
   |--------------------|
   |                    |
 Error               Exception
   |                    |
   |                    |-------------------|
   |                    |                   |
StackOverflowError  Checked Exceptions  RuntimeException
OutOfMemoryError                         |
                                         |
                              Unchecked Exceptions
                              ArithmeticException
                              NullPointerException
                              ArrayIndexOutOfBoundsException
*/