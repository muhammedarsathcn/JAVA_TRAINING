package service;

import Model.Book;
import Repository.BookRepository;
import Validators.InputValidation;

import java.util.List;
import java.util.Map;


/**
 * class to handle booking business logics
 */
public class BookService {

    static BookRepository bookRepository;
    InputValidation inputValidation;

    public BookService() {
        bookRepository = new BookRepository();
        inputValidation = new InputValidation();
    }


    /**
     * method to get input from the user and pass into the repository
     *
     * @param title    of the book
     * @param author   of the book
     * @param category of the book
     *
     */
    public Book addBook(String title, String author, String category) throws Exception {
        String validatedTitle = inputValidation.validateBook(title, "title");
        String validatedAuthor = inputValidation.validateBook(author, "author");
        String validatedCategory = inputValidation.validateBook(category, "category");
        return bookRepository.addBook(validatedTitle, validatedAuthor, validatedCategory);
    }


    /***
     * service method to find book by it id
     * @param id is the book's id
     * @return book of this id else if return null
     */
    public Book getBookById(int id) {
        return bookRepository.getBookById(id);
    }

    /***
     *fetch all the books from repository
     * @return  list of all books
     */
    public List<Book> getAllBooks() {
        return bookRepository.getAllBooks();
    }

    /***
     *fetch all the books from repository based on the category
     * @param category is the category books required
     * @return  list of all books
     */
    public List<Book> getAllBooksByCategory(String category) {
        return bookRepository.getAllBooksByCategory(category);
    }


    /***
     *function to update the book by it id
     *@param bookId is the id of the book to update
     *@param author is the author of the book
     *@param title is the title of the book
     * @param category is the category of the book
     */
    public void updateBookById(int bookId, String author, String title, String category) throws Exception {

        Book book = bookRepository.getBookById(bookId);
        if (book == null) {
            throw new Exception("Book with the given id is not found " + bookId);
        }


        if (book.getIsBorrowed()) {
            throw new Exception("Book is borrowed cant update is metadata!!!");
        }

        String validatedAuthor;
        String validatedTitle;
        String validatedCategory;

        if (!author.isEmpty()) {
            validatedAuthor = inputValidation.validateBook(author, "Author");
        } else {
            validatedAuthor = book.getAuthor();
        }


        if (!title.isEmpty()) {
            validatedTitle = inputValidation.validateBook(title, "Title");
        } else {
            validatedTitle = book.getTitle();
        }


        if (!category.isEmpty()) {
            validatedCategory = inputValidation.validateBook(category, "Category");
        } else {
            validatedCategory = book.getCategory();
        }

        bookRepository.updateBookById(bookId, validatedAuthor, validatedTitle, validatedCategory);

    }

    /***
     *service func to delete the book by its id
     * @param  bookId is the id for which user need to delete
     */
    public void deleteBookById(int bookId) throws Exception {
        Book book = bookRepository.getBookById(bookId);
        if (book == null) {
            throw new Exception("Book is not found in this id");
        }
        if (book.getIsBorrowed()) {
            throw new Exception("Book is already borrowed by someone, cant delete");
        }
        bookRepository.deleteBookById(bookId);
    }


    /***
     *service func to fetch the  all available books
     * @return lists of all available books
     */
    public List<Book> showAllAvailableBooks() {
        return bookRepository.showAllAvailableBooks();
    }

    /**
     * function to return count Of the books by its category
     *
     * @return map of category name and its count
     */
    public Map<String, Long> countOfBooksByCategory() {
        return bookRepository.countOfBooksByCategory();
    }

    /**
     * function to view recentlyViewed books
     *
     * @return lists of 5 books which recently viewed
     */
    public List<Book> recentlyViewedBook() {
        return bookRepository.recentlyViewed();
    }
}
