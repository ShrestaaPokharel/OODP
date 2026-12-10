package workshop;
class Vechicle{
	void Start() {
		System.out.println("Vechile is starting");
	}

class Car extends Vechicle{
	void start() {
		super.start();
		System.out.println("vechicle is starting");
		}
	}
}
public class qno6 {
	public static void main(String[] args) {
		Car C = new Car();
		C.start();
				
	}
}
