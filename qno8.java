package workshop;

abstract class Appliance {

    void turnOn() {
        System.out.println("Appliance is turned on.");
    }
    abstract void operate();
}

class WashingMachine extends Appliance {

    void operate() {
        System.out.println("Washing machine is washing clothes.");
    }
}

public class qno8 {

    public static void main(String[] args) {

        WashingMachine wm = new WashingMachine();

        wm.turnOn();
        wm.operate();
    }
}
