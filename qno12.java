package workshop;

interface A {

    default void show() {
        System.out.println("This is interface A.");
    }
}

interface B {

    default void show() {
        System.out.println("This is interface B.");
    }
}

class C implements A, B {

    public void show() {
        A.super.show();
        B.super.show();

        System.out.println("This is class C.");
    }
}

public class qno12 {

    public static void main(String[] args) {

        C obj = new C();

        obj.show();
    }
}
