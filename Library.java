import java.util.*;
import java.time.LocalDate;

public class Library {
    ArrayList<Book> bookList = new ArrayList<>();
    HashMap<String, Book> bookMap = new HashMap<>();
    Queue<IssueRecord> issuedBooks = new LinkedList<>();
    Stack<IssueRecord> returnHistory = new Stack<>();

    public void addBook(String id, String title, String author, int qty) {
        Book book = new Book(id, title, author, qty);
        bookList.add(book);
        bookMap.put(id, book);
        System.out.println("Book added successfully.");
    }

    public void viewBooks() {
        System.out.println("ID | Title | Author | Quantity");
        for (Book book : bookList) {
            System.out.println(book.id + " | " + book.title + " | " + book.author + " | " + book.quantity);
        }
    }

    public void issueBook(String bookId, Student student) {
        Book book = bookMap.get(bookId);
        if (book != null && book.quantity > 0) {
            book.quantity--;
            issuedBooks.add(new IssueRecord(book, student, LocalDate.now()));
            System.out.println("Book issued to " + student.name);
        } else {
            System.out.println("Book not available.");
        }
    }

    public void returnBook(String bookId, Student student) {
        Iterator<IssueRecord> iterator = issuedBooks.iterator();
        while (iterator.hasNext()) {
            IssueRecord record = iterator.next();
            if (record.book.id.equals(bookId) && record.student.rollNo.equals(student.rollNo)) {
                iterator.remove();
                bookMap.get(bookId).quantity++;
                returnHistory.push(record);
                System.out.println("Book returned by " + student.name);
                return;
            }
        }
        System.out.println("Issue record not found.");
    }
}

