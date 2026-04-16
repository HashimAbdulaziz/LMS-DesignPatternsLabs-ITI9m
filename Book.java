import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public abstract class Book {
    private String title;
    private String author;
    private String publisher;
    private Date publishDate;
    private String category;

    public abstract void process();

    private boolean isAvailable = false; // The state we are tracking


    public int getBorrowDays() {
        return 14;
    }

    private List<Observer> waitingList = new ArrayList<>();

    public void addObserver(Observer user) {
        waitingList.add(user);
    }

    public void removeObserver(Observer user) {
        waitingList.remove(user);
    }

    private void notifyObservers() {
        for (Observer user : waitingList) {
            user.update("The book '" + this.title + "' is now available to borrow!");
        }
    }

    public void setAvailable(boolean available) {
        this.isAvailable = available;
        if (this.isAvailable) {
            notifyObservers(); // Automatically ping everyone!
        }
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getPublisher() { return publisher; }
    public void setPublisher(String publisher) { this.publisher = publisher; }

    public Date getPublishDate() { return publishDate; }
    public void setPublishDate(Date publishDate) { this.publishDate = publishDate; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }


}