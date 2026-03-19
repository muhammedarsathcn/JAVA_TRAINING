package Repository;

import Model.Book;

import java.util.*;
import java.util.stream.Collectors;

/**
 * class to handle data with in - memory using hashmap and lists
 */
public class BookRepository {
    private static int bookId = 0;
    static Map<Integer, Book> booksById;
    static Map<String, LinkedHashSet<Integer>> booksByIdCategory;
    static Deque<Book> recentlyViewedBook;

    public BookRepository() {
        booksById = new HashMap<>();
        booksByIdCategory = new HashMap<>();
        recentlyViewedBook = new LinkedList<>();
    }

    /**
     * method to get input from user and create new book and store in booksById;
     *
     * @param title    of the book
     * @param author   of the book
     * @param category of the book
     *
     */
    public Book addBook(String title, String author, String category) {
        Book newBook = new Book(++bookId, title, author, category);
        booksById.put(newBook.getId(), newBook);
        booksByIdCategory.computeIfAbsent(category, k -> new LinkedHashSet<>()).add(newBook.getId());
        return newBook;
    }


    /***
     *fetch all the books from booksById
     * @return  list of all books
     */
    public List<Book> getAllBooks() {
        return new ArrayList<>(booksById.values());
    }


    /**
     * fetch book by its id
     *
     * @param id is the book id
     * @return the book which have that id or else return null
     *
     */
    public Book getBookById(int id) {
       Book book = booksById.get(id);

       if(book != null){
           if(recentlyViewedBook.size() >= 5){
               recentlyViewedBook.removeLast();
           }

           recentlyViewedBook.addFirst(book);
       }
       return book;
    }


    /**
     * fetch list of books by its category
     *
     * @param category is the category of the book
     * @return the list of book based on its category
     *
     */
    public List<Book> getAllBooksByCategory(String category) {
        return new ArrayList<>(booksById.values()).stream().filter(book -> book.getCategory().equalsIgnoreCase(category)).toList();
    }


    /***
     *function to update the book details
     * @param bookId is the id of the book to update
     * @param author is the author of the book
     * @param title is the title of the book
     * @param category is the category of the book
     */
    public void updateBookById(int bookId, String author, String title, String category) throws Exception {
        Book book = booksById.get(bookId);
        book.setTitle(title);
        book.setAuthor(author);
        book.setCategory(category);
        booksById.put(bookId, book);
    }

    /**
     * function to delete the book from the map based on its id
     *
     * @param bookId is the id need to delete
     *
     */
    public void deleteBookById(int bookId) throws Exception {
        booksById.remove(bookId);
    }

    /***
     *function to fetch all available books from the map
     * @return list of all available books
     */
    public List<Book> showAllAvailableBooks() {
        return booksById.values().stream().filter(book -> !book.getIsBorrowed()).sorted(Comparator.comparing(Book::getTitle)).toList();

    }

    /**
     * function to return count Of the books by its category
     *
     * @return map of category name and its count
     */
    public Map<String, Long> countOfBooksByCategory() {
        return booksById.values().stream().collect(
                Collectors.groupingBy(
                        Book::getCategory,
                        Collectors.counting()
                )
        );
    }

    /**
     * function to view recentlyViewed books
     *
     * @return lists of 5 books which recently viewed
     */
    public List<Book> recentlyViewed(){
      return recentlyViewedBook.stream().toList();
    }
}
