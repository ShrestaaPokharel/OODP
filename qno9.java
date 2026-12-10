package workshop;

interface Runnable {

    void run();
}

class Car2 implements Runnable {

    public void run() {
        System.out.println("Car is running.");
    }
}

public class qno9 {

    public static void main(String[] args) {

        Car2 c = new Car2();

        c.run();
    }
}
