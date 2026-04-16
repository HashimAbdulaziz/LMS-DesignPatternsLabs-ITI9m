public class PremiumBook extends BookDecorator {

    public PremiumBook(Book book) {
        super(book);
    }

    @Override
    public int getBorrowDays() {
        return super.getBorrowDays() + 10;
    }

    @Override
    public void process() {
        super.process();
        System.out.println("Adding Premium features to this book...");
    }
}