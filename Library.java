import java.io.*;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.*;

public class Library {
    public static final int LOAN_DAYS = 14;
    private static final String SEP = "|";

    private final Map<String, Book> books = new HashMap<>();
    private final List<Member> members = new ArrayList<>();

    public static final Comparator<Book> BY_TITLE =
            Comparator.comparing(b -> b.getTitle().toLowerCase());
    public static final Comparator<Book> BY_DUE_DATE =
            Comparator.comparing(Book::getDueDate, Comparator.nullsLast(Comparator.naturalOrder()));

    public boolean addBook(Book b) {
        if (books.containsKey(b.getIsbn())) return false;
        books.put(b.getIsbn(), b);
        return true;
    }

    public boolean addMember(Member m) {
        if (findMember(m.getId()) != null) return false;
        members.add(m);
        return true;
    }

    public Member findMember(String id) {
        for (Member m : members) if (m.getId().equals(id)) return m;
        return null;
    }

    public List<Book> search(String query) {
        String q = query.toLowerCase();
        List<Book> result = new ArrayList<>();
        for (Book b : books.values()) {
            if (b.getTitle().toLowerCase().contains(q) || b.getAuthor().toLowerCase().contains(q))
                result.add(b);
        }
        result.sort(BY_TITLE);
        return result;
    }

    public String issueBook(String isbn, String memberId, LocalDate today) {
        Book b = books.get(isbn);
        Member m = findMember(memberId);
        if (b == null) return "No such book: " + isbn;
        if (m == null) return "No such member: " + memberId;
        if (!b.isAvailable()) return "Book already issued (due " + b.getDueDate() + ").";
        b.issueTo(memberId, today, LOAN_DAYS);
        m.getBorrowedIsbns().add(isbn);
        return "Issued \"" + b.getTitle() + "\" to " + m.getName() + ", due " + b.getDueDate();
    }

    public String returnBook(String isbn) {
        Book b = books.get(isbn);
        if (b == null) return "No such book: " + isbn;
        if (b.isAvailable()) return "That book is not currently issued.";
        Member m = findMember(b.getBorrowerId());
        if (m != null) m.getBorrowedIsbns().remove(isbn);
        b.markReturned();
        return "Returned \"" + b.getTitle() + "\"";
    }

    public List<Book> overdueBooks(LocalDate today) {
        List<Book> result = new ArrayList<>();
        for (Book b : books.values())
            if (!b.isAvailable() && b.getDueDate().isBefore(today)) result.add(b);
        result.sort(BY_DUE_DATE);
        return result;
    }

    public List<Book> allBooksSorted(Comparator<Book> cmp) {
        List<Book> list = new ArrayList<>(books.values());
        list.sort(cmp);
        return list;
    }

    public void save(String booksFile, String membersFile) throws IOException {
        try (PrintWriter w = new PrintWriter(Files.newBufferedWriter(Paths.get(booksFile)))) {
            for (Book b : books.values()) {
                w.println(String.join(SEP, b.getIsbn(), b.getTitle(), b.getAuthor(),
                        String.valueOf(b.isAvailable()),
                        b.getBorrowerId() == null ? "" : b.getBorrowerId(),
                        b.getIssueDate() == null ? "" : b.getIssueDate().toString(),
                        b.getDueDate() == null ? "" : b.getDueDate().toString()));
            }
        }
        try (PrintWriter w = new PrintWriter(Files.newBufferedWriter(Paths.get(membersFile)))) {
            for (Member m : members) w.println(m.getId() + SEP + m.getName());
        }
    }

    public void load(String booksFile, String membersFile) {
        Path mp = Paths.get(membersFile), bp = Paths.get(booksFile);
        try {
            if (Files.exists(mp)) {
                for (String line : Files.readAllLines(mp)) {
                    String[] p = line.split("\\|", -1);
                    if (p.length >= 2) members.add(new Member(p[0], p[1]));
                }
            }
            if (Files.exists(bp)) {
                for (String line : Files.readAllLines(bp)) {
                    String[] p = line.split("\\|", -1);
                    if (p.length < 7) continue;
                    Book b = new Book(p[0], p[1], p[2]);
                    if (p[3].equals("false")) {
                        b.restoreLoan(p[4], LocalDate.parse(p[5]), LocalDate.parse(p[6]));
                        Member m = findMember(p[4]);
                        if (m != null) m.getBorrowedIsbns().add(p[0]);
                    }
                    books.put(b.getIsbn(), b);
                }
            }
        } catch (IOException | RuntimeException e) {
            System.out.println("Could not read data files, starting fresh: " + e.getMessage());
        }
    }
}