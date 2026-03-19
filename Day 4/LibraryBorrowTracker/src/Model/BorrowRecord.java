package Model;

/***
 * this is the model for the borrowRecord to hold
 * details of the  borrow information
 */

public class BorrowRecord {
    private int bookId;
    private String student;

    private String localDate;
    private String action;

    //getters and setters
    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getStudent() {
        return student;
    }

    public void setStudent(String student) {
        this.student = student;
    }

    public String getLocalDate() {
        return localDate;
    }

    public void setLocalDate(String localDate) {
        this.localDate = localDate;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public BorrowRecord(int bookId, String student, String localDate, String action) {
        this.bookId = bookId;
        this.student = student;
        this.localDate = localDate;
        this.action = action;
    }

    public BorrowRecord() {

    }

    @Override
    public String toString() {
        return "BorrowRecord{" +
                "bookId=" + bookId +
                ", student='" + student + '\'' +
                ", localDate='" + localDate + '\'' +
                ", action='" + action + '\'' +
                '}';
    }
}
