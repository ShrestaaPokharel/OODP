package workshop;

interface Readable {
    void read();
}

interface Writable {
    void write();
}

class Book implements Readable, Writable {

    public void read() {
        System.out.println("Reading a book.");
    }

    public void write() {
        System.out.println("Writing in a book.");
    }
}

public class qno11 {

    public static void main(String[] args) {

        Book b = new Book();

        b.read();
        b.write();
    }
}
