public class Librarian extends BorrowHandler {
    @Override
    public void handleRequest(int days) {
        if (days <= 7) {
            System.out.println("Librarian approved the borrowing request for " + days + " days.");
        } else if (nextHandler != null) {
            System.out.println("Librarian cannot approve " + days + " days. Passing to Manager...");
            nextHandler.handleRequest(days);
        } else {
            System.out.println("Request denied: No one available to handle " + days + " days.");
        }
    }
}