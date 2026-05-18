import java.time.LocalDate;

public class IssueRecord {
    Book book;
    Student student;
    LocalDate issueDate;

    public IssueRecord(Book book, Student student, LocalDate issueDate) {
        this.book = book;
        this.student = student;
        this.issueDate = issueDate;
    }
}

