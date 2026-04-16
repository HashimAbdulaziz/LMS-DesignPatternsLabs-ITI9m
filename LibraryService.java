import java.util.ArrayList;
import java.util.List;

public class LibraryService {
    private static LibraryService instance;
    private List<Book> inventory;

    // Librarian -> Manager
    private BorrowHandler borrowHandler;

    private LibraryService() {
        inventory = new ArrayList<>();

        setupStaffChain();
    }

    public static LibraryService getInstance() {
        if (instance == null) {
            synchronized (LibraryService.class) {
                if (instance == null) {
                    instance = new LibraryService();
                }
            }
        }
        return instance;
    }

    private void setupStaffChain() {
        BorrowHandler librarian = new Librarian();
        BorrowHandler manager = new Manager();
        BorrowHandler director = new Director();

        librarian.setNext(manager);
        manager.setNext(director);

        this.borrowHandler = librarian;
    }

    public void requestBorrow(int days) {
        System.out.println("Processing borrowing request for " + days + " days...");
        // Send the request to the top of the chain
        borrowHandler.handleRequest(days);
    }

    public void addBookToLibrary(BookType bookType) {
        Book newBook = BookFactory.createBook(bookType);
        inventory.add(newBook);
        System.out.println("Successfully added a " + bookType + " to inventory.");
    }
}