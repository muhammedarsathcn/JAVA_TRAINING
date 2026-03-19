package Repository;

import Model.Book;
import Model.BorrowRecord;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

/**
 * class for handle borrow repository to manage using hashed map and lists
 */
public class BorrowRepository {

     static Map<Integer, Book> borrowBooks;
      static List<BorrowRecord> history;
      static BookRepository bookRepository;

    public BorrowRepository() {
        borrowBooks = new TreeMap<>();
        history = new ArrayList<>();
        bookRepository = new BookRepository();
    }


    /***
     * function to store borrow book in the borrowBooks
     * @param book is the book need to store in borrowBooks
     */
    public void borrowBook(Book book, BorrowRecord borrowRecord) {
        borrowBooks.put(book.getId(), book);
        history.add(borrowRecord);
    }

    /***
     * function to return the borrowed book
     * @param book is the book need to remove from the borrowBooks
     */
    public void returnBook(Book book) {
        borrowBooks.remove(book.getId());
    }


    /***
     * function to show all borrowed books in descending order
     * @return  list of borrowed books
     */
    public List<BorrowRecord> showBorrowedBooks() {
        return history.stream().sorted(Comparator.comparing(BorrowRecord::getLocalDate)).toList();
    }

    /***
     * function to show top 3 borrowed books
     * @return  map of borrowed books
     */
    public Map<Integer, Long> topThreeBooks() {
        return history.stream().filter(record -> "BORROW".equalsIgnoreCase(record.getAction()))
                .collect(Collectors.groupingBy(
                        BorrowRecord::getBookId,
                        Collectors.counting()
                ))
                .entrySet().stream()
                .sorted(Map.Entry.<Integer, Long>comparingByValue().reversed())
                .limit(3)
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));
    }


    /**
     * function to return the borrow records of the students who borrowed more than two times
     *
     * @return map with key is the student name and value is number of times borrowed
     */
    public Map<String, Long> borrowedStudents() {
        return history.stream().filter(record -> "BORROW".equalsIgnoreCase(record.getAction())).collect(
                Collectors.groupingBy(
                        BorrowRecord::getStudent,
                        Collectors.counting()
                )
        ).entrySet().stream().filter(entry -> entry.getValue() >= 2).collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }


    /**
     * function to return the borrow records between the start and end date
     *
     * @return map with key is the date  and value is bookId
     */
    public Map<String, Integer> dateRangeBorrow(Date start, Date end) {
        SimpleDateFormat formatter = new SimpleDateFormat("EEE MMM dd HH:mm:ss zzz yyyy", Locale.ENGLISH);


        return history.stream()
                .filter(record -> {
                    try {
                        Date recordDate = formatter.parse(record.getLocalDate());
//                        System.out.println("RecordDate: " + recordDate);
                        return !recordDate.before(start) && !recordDate.after(end);
                    } catch (Exception e) {
                        return false;
                    }
                })
                .collect(Collectors.toMap(
                        BorrowRecord::getLocalDate,
                        BorrowRecord::getBookId,
                        (existing, replacement) -> existing,
                        TreeMap::new
                ));
    }


}
