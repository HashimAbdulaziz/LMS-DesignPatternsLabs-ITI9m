public class JsonBookAdapter implements ExternalBookSource {

    // 1. The wrapped Adaptee
    private ExternalBookApi api;

    // 2. The constructor takes the external API and wraps it
    public JsonBookAdapter(ExternalBookApi api) {
        this.api = api;
    }

    @Override
    public Book getBook(String identifier) {
        String jsonData = api.fetchBookJson(identifier);

        System.out.println("Adapter is secretly translating the JSON under the hood...");

        String extractedTitle = "Design Patterns";
        String extractedAuthor = "Erich Gamma";

        Book newBook = BookFactory.createBook(BookType.EBOOK);

        newBook.setTitle(extractedTitle);
        newBook.setAuthor(extractedAuthor);

        return newBook;
    }
}