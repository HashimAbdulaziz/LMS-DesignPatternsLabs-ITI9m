// The Adaptee
public class ExternalBookApi {

    // It returns a raw JSON string instead of a Book object
    public String fetchBookJson(String isbn) {
        System.out.println("Fetching data from external API...");
        return "{\n" +
                "  \"bookTitle\": \"Design Patterns\",\n" +
                "  \"isBorrowable\": true,\n" +
                "  \"authorName\": \"Erich Gamma\",\n" +
                "  \"year\": 1994\n" +
                "}";
    }
}