package ct.prac.sifat.models;

import java.time.LocalDate;

public class BookIssue {
    private String student;
    private String book;
    private LocalDate issueDate;
    private LocalDate returnDate;

    public BookIssue(String student, String book, LocalDate issueDate, LocalDate returnDate) {
        this.student = student;
        this.book = book;
        this.issueDate = issueDate;
        this.returnDate = returnDate;
    }

    public String getStudent() { return student; }
    public String getBook() { return book; }
    public LocalDate getIssueDate() { return issueDate; }
    public LocalDate getReturnDate() { return returnDate; }
}
