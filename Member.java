import java.util.ArrayList;
import java.util.List;

public class Member {
    private final String id;
    private final String name;
    private final List<String> borrowedIsbns = new ArrayList<>();

    public Member(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public List<String> getBorrowedIsbns() { return borrowedIsbns; }

    @Override
    public String toString() {
        return id + " - " + name + " (borrowed: " + borrowedIsbns + ")";
    }
}