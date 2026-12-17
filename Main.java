import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    static final String BOOKS = "books.txt";
    static final String MEMBERS = "members.txt";

    public static void main(String[] args) {
        Library lib = new Library();
        lib.load(BOOKS, MEMBERS);
        Scanner in = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Library Menu ===");
            System.out.println("1. Add book        2. Add member");
            System.out.println("3. Search books    4. Issue book");
            System.out.println("5. Return book     6. List overdue");
            System.out.println("7. List all (by title)  8. List all (by due date)");
            System.out.println("9. Save & exit");
            System.out.print("Choice: ");
            String choice = in.nextLine().trim();
            LocalDate today = LocalDate.now();

            switch (choice) {
                case "1" -> {
                    System.out.print("ISBN: "); String isbn = in.nextLine().trim();
                    System.out.print("Title: "); String t = in.nextLine().trim();
                    System.out.print("Author: "); String a = in.nextLine().trim();
                    System.out.println(lib.addBook(new Book(isbn, t, a)) ? "Book added." : "ISBN already exists.");
                }
                case "2" -> {
                    System.out.print("Member id: "); String id = in.nextLine().trim();
                    System.out.print("Name: "); String n = in.nextLine().trim();
                    System.out.println(lib.addMember(new Member(id, n)) ? "Member added." : "Member id already exists.");
                }
                case "3" -> {
                    System.out.print("Search title/author: ");
                    print(lib.search(in.nextLine().trim()));
                }
                case "4" -> {
                    System.out.print("ISBN: "); String isbn = in.nextLine().trim();
                    System.out.print("Member id: "); String id = in.nextLine().trim();
                    System.out.println(lib.issueBook(isbn, id, today));
                }
                case "5" -> {
                    System.out.print("ISBN: ");
                    System.out.println(lib.returnBook(in.nextLine().trim()));
                }
                case "6" -> print(lib.overdueBooks(today));
                case "7" -> print(lib.allBooksSorted(Library.BY_TITLE));
                case "8" -> print(lib.allBooksSorted(Library.BY_DUE_DATE));
                case "9" -> {
                    try {
                        lib.save(BOOKS, MEMBERS);
                        System.out.println("Saved. Goodbye!");
                    } catch (IOException e) {
                        System.out.println("Save failed: " + e.getMessage());
                    }
                    in.close();
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    static void print(List<Book> list) {
        if (list.isEmpty()) System.out.println("(none)");
        else list.forEach(System.out::println);
    }
}