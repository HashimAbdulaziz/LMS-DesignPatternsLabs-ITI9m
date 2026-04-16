public abstract class BorrowHandler {
    protected BorrowHandler nextHandler;

    public void setNext(BorrowHandler nextHandler) {
        this.nextHandler = nextHandler;
    }

    public abstract void handleRequest(int days);
}