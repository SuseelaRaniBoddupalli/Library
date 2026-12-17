# Library Management with Collections and Files

A console-based Library Management System in Java. It uses the Java Collections Framework, `LocalDate` for dates, and text files to save data between runs.

## Features
- Add books and members
- Search books by title or author (case-insensitive)
- Issue and return books (14-day loan)
- List overdue books
- Sort books by title or by due date using `Comparator`
- Save and load data from files, so it survives a restart

## Data Structures
- Books: `HashMap<String, Book>` keyed by ISBN
- Members: `ArrayList<Member>`
- Dates: `LocalDate` (due date = issue date + 14 days)
- Files: `books.txt` and `members.txt` (pipe-separated)

## Project Structure
```
Book.java      - book details and loan info
Member.java    - member details and borrowed books
Library.java   - all features, sorting and file save/load
Main.java      - console menu
```

## How to Run (VS Code)
1. Install JDK 17 or newer and the "Extension Pack for Java" in VS Code.
2. Open this folder in VS Code (File > Open Folder).
3. Open `Main.java` and click **Run**, or use the terminal:
```
javac *.java
java Main
```

## Checks Done
- A book cannot be issued to two members at once.
- Searching "harry" finds "Harry Potter".
- If the data files are missing on the first run, the program starts empty and does not crash.

## Sample Session
```
=== Library Menu ===
1. Add book        2. Add member
3. Search books    4. Issue book
5. Return book     6. List overdue
7. List all (by title)  8. List all (by due date)
9. Save & exit
Choice: 1
ISBN: 111
Title: harry porter
Author: J.K. Rowling
Book added.

=== Library Menu ===
1. Add book        2. Add member
3. Search books    4. Issue book
5. Return book     6. List overdue
7. List all (by title)  8. List all (by due date)
9. Save & exit
Choice: 1
ISBN: 222
Title: The Hobbit
Author: Tolkien
Book added.

=== Library Menu ===
1. Add book        2. Add member
3. Search books    4. Issue book
5. Return book     6. List overdue
7. List all (by title)  8. List all (by due date)
9. Save & exit
Choice: 2
Member id: M1
Name: Manohar
Member added.

=== Library Menu ===
1. Add book        2. Add member
3. Search books    4. Issue book
5. Return book     6. List overdue
7. List all (by title)  8. List all (by due date)
9. Save & exit
Choice: 3
Search title/author: harry
[111] "harry porter" by J.K. Rowling - Available

=== Library Menu ===
1. Add book        2. Add member
3. Search books    4. Issue book
5. Return book     6. List overdue
7. List all (by title)  8. List all (by due date)
9. Save & exit
Choice: 4
ISBN: 111
Member id: M1
Issued "harry porter" to Manohar, due 2026-12-26

=== Library Menu ===
1. Add book        2. Add member
3. Search books    4. Issue book
5. Return book     6. List overdue
7. List all (by title)  8. List all (by due date)
9. Save & exit
Choice: 4
ISBN: 111
Member id: M1
Book already issued (due 2026-12-26).

=== Library Menu ===
1. Add book        2. Add member
3. Search books    4. Issue book
5. Return book     6. List overdue
7. List all (by title)  8. List all (by due date)
9. Save & exit
Choice: 7
[111] "harry porter" by J.K. Rowling - Borrowed by M1, due 2026-12-26
[222] "The Hobbit" by Tolkien - Available

=== Library Menu ===
1. Add book        2. Add member
3. Search books    4. Issue book
5. Return book     6. List overdue
7. List all (by title)  8. List all (by due date)
9. Save & exit
Choice: 6
(none)

=== Library Menu ===
1. Add book        2. Add member
3. Search books    4. Issue book
5. Return book     6. List overdue
7. List all (by title)  8. List all (by due date)
9. Save & exit
Choice: 5
ISBN: 111
Returned "harry porter"

=== Library Menu ===
1. Add book        2. Add member
3. Search books    4. Issue book
5. Return book     6. List overdue
7. List all (by title)  8. List all (by due date)
9. Save & exit
Choice: 9
Saved. Goodbye!