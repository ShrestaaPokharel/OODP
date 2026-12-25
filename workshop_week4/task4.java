package workshop_week4;

public class task4 {

	    public static void main(String[] args) {

	        try {

	            int a = 10 / 0;

	            int numbers[] = {10, 20, 30};
	            System.out.println(numbers[5]);

	            String name = null;
	            System.out.println(name.length());

	        } catch (ArithmeticException e) {

	            System.out.println("Arithmetic Exception occurred");

	        } catch (ArrayIndexOutOfBoundsException e) {

	            System.out.println("Array Index Exception occurred");

	        } catch (NullPointerException e) {

	            System.out.println("Null Pointer Exception occurred");
	        }
	    }
	}