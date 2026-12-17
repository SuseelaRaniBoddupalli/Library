import java.time.LocalDate;

public class Book {
    private final String isbn;
    private final String title;
    private final String author;
    private boolean available = true;
    private String borrowerId;
    private LocalDate issueDate;
    private LocalDate dueDate;

    public Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
    }

    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public boolean isAvailable() { return available; }
    public String getBorrowerId() { return borrowerId; }
    public LocalDate getIssueDate() { return issueDate; }
    public LocalDate getDueDate() { return dueDate; }

    public void issueTo(String memberId, LocalDate issued, int loanDays) {
        available = false;
        borrowerId = memberId;
        issueDate = issued;
        dueDate = issued.plusDays(loanDays);
    }

    public void markReturned() {
        available = true;
        borrowerId = null;
        issueDate = null;
        dueDate = null;
    }

    public void restoreLoan(String memberId, LocalDate issued, LocalDate due) {
        available = false;
        borrowerId = memberId;
        issueDate = issued;
        dueDate = due;
    }

    @Override
    public String toString() {
        String status = available ? "Available" : "Borrowed by " + borrowerId + ", due " + dueDate;
        return String.format("[%s] \"%s\" by %s - %s", isbn, title, author, status);
    }
}