
class Book {

    int bookId;
    String title;
    String author;
    double price;

    // Static variable to count books
    static int totalBooks = 0;

    // Constructor
    Book(int id, String t, String a, double p) {
        bookId = id;
        title = t;
        author = a;
        price = p;

        totalBooks++;
    }

    // Display book information
    void display() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: Rs. " + price);
    }

    // Search by Book ID
    void search(int id) {
        if (bookId == id) {
            System.out.println("Book found!");
            display();
        } else {
            System.out.println("Book not found!");
        }
    }

    // Search by Title
    void search(String t) {
        if (title.equalsIgnoreCase(t)) {
            System.out.println("Book found!");
            display();
        } else {
            System.out.println("Book not found!");
        }
    }

    // Compare two books and return the costlier book
    Book compare(Book b) {
        if (price > b.price) {
            return this;
        } else {
            return b;
        }
    }
}

public class BookDemo {

    public static void main(String[] args) {

        // Creating book objects
        Book b1 = new Book(101, "Java Programming", "James Gosling", 500);
        Book b2 = new Book(102, "Python Basics", "John Smith", 650);
        Book b3 = new Book(103, "Data Structures", "Mark Allen", 450);

        // Display book information
        System.out.println("BOOK DETAILS");
        b1.display();
        System.out.println();

        b2.display();
        System.out.println();

        b3.display();
        System.out.println();

        // Search by Book ID
        System.out.println("SEARCH BY BOOK ID");
        b1.search(101);
        System.out.println();

        // Search by Title
        System.out.println("SEARCH BY TITLE");
        b2.search("Python Basics");
        System.out.println();

        // Compare two books
        System.out.println("COSTLIER BOOK");
        Book costly = b1.compare(b2);
        costly.display();

        // Display total number of books
        System.out.println();
        System.out.println("Total Books Created: " + Book.totalBooks);
    }
}
