public class Main {
    public static void main(String[] args) {
        Book myBook = BookFactory.createBook(BookType.EBOOK);
        System.out.println("Standard Days: " + myBook.getBorrowDays()); // Prints 14

        Book myPremiumBook = new PremiumBook(myBook);
        System.out.println("Premium Days: " + myPremiumBook.getBorrowDays()); // prints 24

        LibraryService library = LibraryService.getInstance();

        library.requestBorrow(5);
        library.requestBorrow(12);
        library.requestBorrow(21);


        // test Adaptor
        ExternalBookApi legacyApi = new ExternalBookApi();
        ExternalBookSource bookSource = new JsonBookAdapter(legacyApi);

        Book importedBook = bookSource.getBook("ISBN-12345");

        System.out.println("Successfully imported: " + importedBook.getTitle());

        // Observer
        Book popularBook = BookFactory.createBook(BookType.EBOOK);
        popularBook.setTitle("Design Patterns in Java");
        popularBook.setAvailable(false); // Currently checked out

        User hashim = new User("Hashim");
        User ahmed = new User("Ahmed");

        System.out.println("Hashim and Ahmed joined the waiting list...");
        popularBook.addObserver(hashim);
        popularBook.addObserver(ahmed);

        System.out.println("\n--- A week later, a librarian returns the book ---");

        popularBook.setAvailable(true);

    }
}