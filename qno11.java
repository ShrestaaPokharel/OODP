
class Book {
    String title;
    String author;
    int year;

    Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    @Override
    public String toString() {
        return "Title: " + title + ", Author: " + author + ", Year: " + year;
    }
}

public class qno11 {
    public static void main(String[] args) {

        Book book = new Book("Java Programming", "James Gosling", 1995);

        System.out.println(book);
    }
}

