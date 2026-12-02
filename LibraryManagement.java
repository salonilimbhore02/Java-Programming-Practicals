import java.util.*;

public class LibraryManagement {
    public static void main(String[] args) {
        ArrayList<String> books = new ArrayList<>();

        books.add("Java");
        books.add("Python");
        books.add("C++");

        System.out.println("Library Books:");

        for (String book : books) {
            System.out.println(book);
        }
    }
}
