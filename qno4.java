package workshop;

interface Flyable{
	void Fly();
}
class Bird implements Flyable{
	public void Fly() {
		System.out.println("Bird is flying");
	}
}
class Animals{
	void Eat() {
		System.out.println("birds are eating");
	}
}
class Eagle extends Animals implements Flyable{
	public void Eat() {
		System.out.println("Eagle is Eating ");
	}	
	public void Fly() {
		System.out.println("Eagle is Flying");
	}	
	
}

public class qno4 {
	public static void main (String[] args) {
		Eagle E = new Eagle();
		E.Fly();
		E.Eat();
				
	}
	
}
