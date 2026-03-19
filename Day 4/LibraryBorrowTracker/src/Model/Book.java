package Model;

/**
 * this is the model for book which holds the details of the book
 *
 */
public class Book {


    private int id;
    private String title;
    private String author;
    private String category;
    private boolean isBorrowed = false;
    private String borrowedBy = null;
    private String borrowedOn = null;

    //getters and setters for
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public boolean getIsBorrowed() {
        return isBorrowed;
    }

    public void setIsBorrowed(boolean borrowed) {
        isBorrowed = borrowed;
    }

    public String getBorrowedBy() {
        return borrowedBy;
    }

    public void setBorrowedBy(String borrowedBy) {
        this.borrowedBy = borrowedBy;
    }

    public String getBorrowedOn() {
        return borrowedOn;
    }

    public void setBorrowedOn(String borrowedOn) {
        this.borrowedOn = borrowedOn;
    }

    //toString
    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", category='" + category + '\'' +
                '}';
    }


    /***
     *arg constructor
     */

    public Book(int id, String title, String author, String category) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.category = category;
    }

    /***
     * no Arg constructor
     */

    public Book() {
    }
}
