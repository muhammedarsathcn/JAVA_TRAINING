package controller;

import Model.Book;
import service.BookService;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * class to handle book requests
 */
public class BookController {

    BookService bookService;

    public BookController() {
        bookService = new BookService();
    }

    /**
     * method to get input from the user and pass into service
     *
     * @param title    of the book
     * @param author   of the book
     * @param category of the book
     *
     */
    public Book addBook(String title, String author, String category) throws Exception {
        Book newBook = bookService.addBook(title, author, category);
        System.out.println("New book added...");
        return newBook;
    }

    /**
     * to get particular by its id
     *
     * @param bookId is the id of the book
     *
     */
    public Book getBookById(int bookId) {

        return bookService.getBookById(bookId);
    }

    /**
     * to get all book
     *
     * @return collections of all the books
     *
     */
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    /**
     * to get all books by category
     *
     * @param category this is the category need to fetch book
     * @return collections of all the books by its
     *
     *
     */
    public List<Book> getBooksByCategory(String category) {

        return bookService.getAllBooksByCategory(category);
    }

    /**
     * to update the book by its id
     *
     * @param bookId   is the id of the book which is need to update
     * @param author   is the author to replace existing author
     * @param title    is the title to replace existing title
     * @param category is the category replace the existing category
     *
     */
    public void updatedBook(int bookId, String author, String title, String category) throws Exception {
        bookService.updateBookById(bookId, author, title, category);
    }

    /**
     * to delete the book by its id
     *
     * @param bookId is the id of the book which is need to delete
     *
     */
    public void deleteBookById(int bookId) throws Exception {
        bookService.deleteBookById(bookId);
    }


    /**
     * to fetch all available books
     *
     * @return lists of all available books
     *
     */
    public List<Book> showAllAvailableBooks() {
        return bookService.showAllAvailableBooks();
    }


    /**
     * function to return count Of the books by its category
     *
     * @return map of category name and its count
     */
    public Map<String, Long> countOfBooksByCategory() {
        return bookService.countOfBooksByCategory();
    }

    /**
     * function to view recentlyViewed books
     *
     * @return lists of 5 books which recently viewed
     */
    public List<Book> recentlyReviewed() {
        return bookService.recentlyViewedBook();
    }
}
