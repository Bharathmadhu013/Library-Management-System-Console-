import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book Added Successfully.");
    }

    public void displayBooks() {

        if (books.isEmpty()) {
            System.out.println("No Books Available.");
            return;
        }

        for (Book b : books) {
            System.out.println("----------------------");
            System.out.println(b);
        }
    }

    public Book searchBook(int id) {

        for (Book b : books) {
            if (b.getId() == id)
                return b;
        }

        return null;
    }

    public void issueBook(int id) {

        Book b = searchBook(id);

        if (b == null) {
            System.out.println("Book Not Found.");
            return;
        }

        if (b.isIssued()) {
            System.out.println("Book Already Issued.");
        } else {
            b.issueBook();
            System.out.println("Book Issued Successfully.");
        }
    }

    public void returnBook(int id) {

        Book b = searchBook(id);

        if (b == null) {
            System.out.println("Book Not Found.");
            return;
        }

        if (!b.isIssued()) {
            System.out.println("Book Already Available.");
        } else {
            b.returnBook();
            System.out.println("Book Returned Successfully.");
        }
    }

    public void deleteBook(int id) {

        Book b = searchBook(id);

        if (b != null) {
            books.remove(b);
            System.out.println("Book Deleted Successfully.");
        } else {
            System.out.println("Book Not Found.");
        }
    }
}