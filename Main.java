import java.util.*;

public class Main {
    public static void main(String[] args) {
        Library lib = new Library();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== Library Menu ===");
            System.out.println("1. Add Book\n2. View Books\n3. Issue Book\n4. Return Book\n5. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt(); sc.nextLine();
            switch (ch) {
                case 1:
                    System.out.print("Book ID: ");
                    String id = sc.nextLine();
                    System.out.print("Title: ");
                    String title = sc.nextLine();
                    System.out.print("Author: ");
                    String author = sc.nextLine();
                    System.out.print("Quantity: ");
                    int qty = sc.nextInt(); sc.nextLine();
                    lib.addBook(id, title, author, qty);
                    break;
                case 2:
                    lib.viewBooks();
                    break;
                case 3:
                    System.out.print("Book ID: ");
                    String bid = sc.nextLine();
                    System.out.print("Student Roll No: ");
                    String sid = sc.nextLine();
                    System.out.print("Student Name: ");
                    String sname = sc.nextLine();
                    lib.issueBook(bid, new Student(sid, sname));
                    break;
                case 4:
                    System.out.print("Book ID: ");
                    String rid = sc.nextLine();
                    System.out.print("Student Roll No: ");
                    String rsid = sc.nextLine();
                    System.out.print("Student Name: ");
                    String rsname = sc.nextLine();
                    lib.returnBook(rid, new Student(rsid, rsname));
                    break;
                case 5:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}


