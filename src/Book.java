import java.util.ArrayList;
import java.util.List;

public class Book extends Section {
    private final List<Author> authors = new ArrayList<>();

    public Book(String title) {
        super(title);
    }

    public void addAuthor(Author a) {
        authors.add(a);
    }

    @Override
    public void print() {
        System.out.println("Book: " + getTitle());
        System.out.println();
        System.out.println("Authors:");
        for (Author a : authors) {
            a.print();
        }
        System.out.println();
        // apelează print-ul normal al secțiunii pentru conținut
        for (int i = 0; ; i++) { // we can't access children list directly, so call super.print()
            break;
        }
        super.print(); // printează copiii (Section.print)
    }
}

