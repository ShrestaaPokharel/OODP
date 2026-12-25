package workshop_week4;

import java.io.IOException;

public class task10 {

    static void checkFile() throws IOException {

        throw new IOException("File reading problem!");
    }

    public static void main(String[] args) {

        try {

            checkFile();

        } catch (IOException e) {

            System.out.println("Exception handled: " + e.getMessage());
        }
    }
}