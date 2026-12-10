package workshop;

class Animal{
	void Sound() {
		System.out.println("these are my animals");
	}
}
class Dog extends Animal{
	void Sound() {
		System.out.println("Barks");
	}
}
class Cat extends Animal{
	void Sound() {
		System.out.println("Meow");
		
	}
}

public class qno3 {
	public static void main(String[] args) {
		
		Dog D = new Dog();
		Cat C = new Cat();
		
		D.Sound();
		C.Sound();
	}
}
