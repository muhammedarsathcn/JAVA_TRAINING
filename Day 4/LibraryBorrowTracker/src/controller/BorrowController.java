package controller;

import Model.BorrowRecord;
import service.BorrowBookService;

import java.util.List;
import java.util.Map;

/***
 * entry class for Borrow actions
 */
public class BorrowController {

    BorrowBookService borrowBookService;

    public BorrowController() {
        borrowBookService = new BorrowBookService();
    }

    /***
     *controller function to process the borrow book
     * @param bookId is the book need to borrow
     * @param studentName is the student who need to borrow this book
     */
    public void borrowBook(int bookId, String studentName) throws Exception {
        borrowBookService.borrowBook(bookId, studentName);
    }

    /***
     * controller function to process the return book
     * @param bookId is the book need to borrow
     */
    public void returnBook(int bookId) throws Exception {
        borrowBookService.returnBook(bookId);
    }

    /***
     * controller function to show all borrowed books
     * @return list of borrowed books
     */
    public List<BorrowRecord> showBorrowedBook() {
        return borrowBookService.showBorrowRecords();
    }

    /***
     * function to show top 3 borrowed books
     * @return  map of borrowed books
     */
    public Map<Integer, Long> topThreeBooks() {
        return borrowBookService.topThreeBorrowedBooks();
    }

    /**
     * function to return the students who borrowed more than two times
     *
     * @return map with key is the student name and value is number of times borrowed
     */
    public Map<String, Long> borrowedStudents() {
        return borrowBookService.borrowedStudents();
    }

    /**
     * To find the Range and Index queries
     *
     * @param startDate is the starting range
     * @param endDate   is the ending range
     * @return TreeMap of borrowRecords in the range of the given dates
     */
    public Map<String, Integer> dateRangeBorrow(String startDate, String endDate) {
        return borrowBookService.dateRangeBorrow(startDate, endDate);
    }


}
