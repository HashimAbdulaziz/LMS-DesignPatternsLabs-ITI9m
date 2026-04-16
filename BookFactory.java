public class BookFactory {

    public static Book createBook(BookType bookType) {
        switch (bookType) {
            case EBOOK:
                return new EBook();
            case PDF:
                return new PdfBook();
            case DOCX:
                return new DocxBook();
            case REGULAR:
                return new RegularBook();

            default:
                throw new IllegalArgumentException("Unsupported book type: " + bookType);
        }
    }
}