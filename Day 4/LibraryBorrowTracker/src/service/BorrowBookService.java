package service;

import Model.Book;
import Model.BorrowRecord;
import Repository.BookRepository;
import Repository.BorrowRepository;
import Validators.InputValidation;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * service class to implement business logic for borrow booking
 */
public class BorrowBookService {

    static BorrowRepository borrowRepository;
    InputValidation inputValidation;
    static BookRepository bookRepository;

    public BorrowBookService() {
        borrowRepository = new BorrowRepository();
        inputValidation = new InputValidation();
        bookRepository = new BookRepository();
    }


    /***
     *service function to process the borrow book
     * @param bookId is the book need to borrow
     * @param studentName is the student who need to borrow this book
     */
    public void borrowBook(int bookId, String studentName) throws Exception {

        String validatedStudentName = inputValidation.validateBook(studentName, "Student Name");

        Book book = bookRepository.getBookById(bookId);
        if (book == null) {
            throw new Exception("Book is not found by this id: " + bookId);
        }

        if (book.getBorrowedBy() != null) {
            throw new Exception("Book is already borrowed by another student");
        }

        book.setIsBorrowed(true);
        book.setBorrowedBy(validatedStudentName);
        book.setBorrowedOn(String.valueOf(new Date()));
        BorrowRecord borrowRecord = new BorrowRecord(bookId, validatedStudentName, String.valueOf(new Date()), "BORROW");
        borrowRepository.borrowBook(book, borrowRecord);
    }

    /***
     *service function to return the borrowed book
     * @param bookId is the book need to return
     */
    public void returnBook(int bookId) throws Exception {
        Book book = bookRepository.getBookById(bookId);

        if (book == null) {
            throw new Exception("Book is not found by this id: " + bookId);
        }
        book.setBorrowedOn(null);
        book.setBorrowedBy(null);
        book.setIsBorrowed(false);

        borrowRepository.returnBook(book);
    }

    /**
     * function to show all borrowed books
     *
     * @return list of borrowed book
     */
    public List<BorrowRecord> showBorrowRecords() {
        return borrowRepository.showBorrowedBooks();
    }

    /***
     * function to show top 3 borrowed books
     * @return  map of borrowed books
     */
    public Map<Integer, Long> topThreeBorrowedBooks() {
        return borrowRepository.topThreeBooks();
    }

    /**
     * function to return the students who borrowed more than two times
     *
     * @return map with key is the student name and value is number of times borrowed
     */
    public Map<String, Long> borrowedStudents() {
        return borrowRepository.borrowedStudents();
    }

    /**
     * To find the Range and Index queries
     *
     * @param startDate is the starting range
     * @param endDate   is the ending range
     * @return TreeMap of borrowRecords in the range of the given dates
     */
    public Map<String, Integer> dateRangeBorrow(String startDate, String endDate) {
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        try {
            Date start = formatter.parse(startDate);
            Date end = formatter.parse(endDate);


            return borrowRepository.dateRangeBorrow(start, end);
        } catch (ParseException e) {
            throw new RuntimeException("Invalid date format. Please use yyyy-MM-dd");
        }
    }


}
