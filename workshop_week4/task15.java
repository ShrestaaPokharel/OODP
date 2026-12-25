package workshop_week4;

import java.io.IOException;

public class task15 {
    static void method1() throws IOException {

        throw new IOException("Exception in method1");
    }

    static void method2() throws IOException {

        method1();
    }

    static void method3() {

        try {

            method2();

        } catch (IOException e) {

            System.out.println("Exception handled in method3");
            System.out.println(e.getMessage());
        }
    }

    public static void main(String[] args) {

        method3();
    }
}