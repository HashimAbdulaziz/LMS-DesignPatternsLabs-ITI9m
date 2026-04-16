public interface Observer {
    // Every subscriber must have a way to receive a message
    void update(String message);
}