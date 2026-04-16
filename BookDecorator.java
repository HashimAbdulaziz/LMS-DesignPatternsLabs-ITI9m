public abstract class BookDecorator extends Book {
    protected Book wrappedBook; // Composition relation

    public BookDecorator(Book book) {
        this.wrappedBook = book;
    }

    @Override
    public void process() {
        wrappedBook.process();
    }

    @Override
    public int getBorrowDays() {
        return wrappedBook.getBorrowDays();
    }
}