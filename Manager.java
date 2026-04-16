public class Manager extends BorrowHandler {
    @Override
    public void handleRequest(int days) {
        if (days <= 14) {
            System.out.println("Manager approved the borrowing request for " + days + " days.");
        } else if (nextHandler != null) {
            System.out.println("Manager cannot approve " + days + " days. Passing to Director...");
            nextHandler.handleRequest(days);
        } else {
            System.out.println("Request denied: No one available to handle " + days + " days.");
        }
    }
}