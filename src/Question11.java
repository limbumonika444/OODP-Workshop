
class Book {

    String title;
    String author;
    int year;

    Book(String title, String author, int year) {

        this.title = title;
        this.author = author;
        this.year = year;
    }

    public String toString() {

        return "Title: " + title +
               ", Author: " + author +
               ", Year: " + year;
    }
}

public class Question11 {

    public static void main(String[] args) {

        Book book1 = new Book("Java", "Monikaa", 2026);

        System.out.println(book1);
    }
}