public class Director extends BorrowHandler {
    @Override
    public void handleRequest(int days) {
        if (days >= 15) {
            System.out.println("Director approved the extended borrowing request for " + days + " days.");
        } else if (nextHandler != null) {
            nextHandler.handleRequest(days);
        } else {
            System.out.println("Request denied: Invalid borrowing duration.");
        }
    }
}