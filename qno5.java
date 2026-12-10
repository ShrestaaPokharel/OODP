package workshop;
class Animal1{
	Animal1(){
		System.out.println("Animal Created");
	}
}
class Dog1 extends Animal1{
	Dog1(){
		super();
		System.out.println("Dog Created");
		}
}

public class qno5 {
	public static void main(String[] args) {
		Dog1 D = new Dog1();
	}
}
