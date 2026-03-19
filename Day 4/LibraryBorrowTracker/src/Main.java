import Model.Book;
import Model.BorrowRecord;
import controller.BookController;
import controller.BorrowController;
import service.BookService;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

/***
 * starting point of the library borrow tracker
 *
 */

class Main {
    static BookController bookController = new BookController();
    static BorrowController borrowController = new BorrowController();


    static void main() {
        System.out.println("Library Borrow Tracker started....");
        Scanner scanner = new Scanner(System.in);
        while (true) {
            showMenu();
            try {
                System.out.print("Enter your choice here: ");
                int choice = scanner.nextByte();
                scanner.nextLine();
                switch (choice) {
                    case 1 -> handleAddBook(scanner);
                    case 2 -> handleGetBookById(scanner);
                    case 3 -> handleGetAllBook();
                    case 4 -> handleGetAllBookCategory(scanner);
                    case 5 -> handleUpdateBook(scanner);
                    case 6 -> handleDeleteBookById(scanner);
                    case 7 -> handleBorrowBook(scanner);
                    case 8 -> handleReturnBook(scanner);
                    case 9 -> showAllAvailableBooks();
                    case 10 -> showAllBorrowedBooks();
                    case 11 -> countOfBooksByCategory();
                    case 12 -> topThreeBorrowedBooks();
                    case 13 -> borrowedStudent();
                    case 14 -> dateRangeBorrow(scanner);
                    case 15 -> recentlyViewed();
                    case 16 -> {
                        System.exit(0);
                        scanner.close();
                    }
                    default -> System.out.println("Enter valid choice");
                }
            } catch (java.util.InputMismatchException e) {
                System.out.println("Invalid input type please enter valid input");
                scanner.nextLine();
            }
        }

    }

    /***
     * function to show menu for user's understanding
     */
    private static void showMenu() {
        System.out.println("Enter 1 for add new Book");
        System.out.println("Enter 2 for get Book by id");
        System.out.println("Enter 3 for get all books");
        System.out.println("Enter 4 for get all book by category");
        System.out.println("Enter 5 for update book data");
        System.out.println("Enter 6 for delete book data");
        System.out.println("Enter 7 to Borrow a book");
        System.out.println("Enter 8 to Return a book");
        System.out.println("Enter 9 to show all available books");
        System.out.println("Enter 10 to show all borrowed records");
        System.out.println("Enter 11 to show books count based on it category ");
        System.out.println("Enter 12 to show top 3 borrowed books ");
        System.out.println("Enter 13 to show students who borrowed 2 or more times");
        System.out.println("Enter 14 to show borrowed Records between a date range");
        System.out.println("Enter 15 to view the recently viewed book");
        System.out.println("Enter 16 to End");

    }

    /**
     * this is the entry point for handle to add new book
     *
     * @param scanner is to get input from the user
     *
     */
    private static void handleAddBook(Scanner scanner) {
        try {
            System.out.print("Enter the book title: ");
            String title = scanner.nextLine();
            System.out.print("Enter the book author: ");
            String author = scanner.nextLine();
            System.out.print("Enter the book category: ");
            String category = scanner.nextLine();

            Book book = bookController.addBook(title, author, category);
            System.out.println(book);

        } catch (Exception e) {
            System.out.println("Operation Failed: " + e.getMessage());
        }
    }

    /**
     * entry point for getting book by its id
     *
     * @param scanner is to get input from the user
     */
    public static void handleGetBookById(Scanner scanner) {
        System.out.print("Enter the book id: ");
        int bookId = scanner.nextByte();
        scanner.nextLine();
        Book book = bookController.getBookById(bookId);
        if (book != null) {
            System.out.println(book);
        } else {
            System.out.println("Book is not found for the id: " + bookId);
        }
    }

    /***
     * entry point to get all books
     */
    private static void handleGetAllBook() {
        try {
            List<Book> bookList = bookController.getAllBooks();
            System.out.println("List of All books:  ");
            for (Book book : bookList) {
                System.out.println(book);
            }
        } catch (Exception e) {
            System.out.println("Operation Failed: " + e.getMessage());
        }
    }

    /***
     * entry point to get all books by its category
     * @param  scanner to get user input
     */
    private static void handleGetAllBookCategory(Scanner scanner) {
        System.out.print("Enter the category: ");
        String category = scanner.nextLine();
        List<Book> booksByCategory = bookController.getBooksByCategory(category);
        if (booksByCategory.isEmpty()) {
            System.out.println("No books found in this category");
        } else {
            System.out.println(booksByCategory);
        }
    }

    /***
     * entry point to update1
     * a book by its id
     * @param  scanner to get user input
     */
    private static void handleUpdateBook(Scanner scanner) {
        try {
            System.out.print("Enter the book Id: ");
            int bookId = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Enter the Title: ");
            String title = scanner.nextLine();

            System.out.print("Enter the Author: ");
            String author = scanner.nextLine();

            System.out.print("Enter the Category: ");
            String category = scanner.nextLine();

            bookController.updatedBook(bookId, author, title, category);
            System.out.println("The book is updated successfully...");
        } catch (Exception e) {
            System.out.println("Operation Failed: " + e.getMessage());
        }
    }

    /***
     * entry point to delete a book by its id
     * @param  scanner to get user input
     */
    private static void handleDeleteBookById(Scanner scanner) {
        try {
            System.out.print("Enter the book Id: ");
            int bookId = scanner.nextInt();
            bookController.deleteBookById(bookId);
            System.out.println("The book is deleted with the id " + bookId);
        } catch (Exception e) {
            System.out.println("Operation Failed: " + e.getMessage());
        }
    }

    /***
     * entry point to borrow a book by its id
     * @param  scanner to get user input
     */
    private static void handleBorrowBook(Scanner scanner) {
        try {
            System.out.print("Enter the BookId: ");
            int bookId = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Enter the student name: ");
            String studentName = scanner.nextLine();
            borrowController.borrowBook(bookId, studentName);
            System.out.println("The book with the id " + bookId + " is borrowed by " + studentName);
        } catch (Exception e) {
            System.out.println("Operation Failed: " + e.getMessage());
        }


    }

    /***
     * entry point to return a book by its id
     * @param  scanner to get user input
     */
    private static void handleReturnBook(Scanner scanner) {
        try {
            System.out.print("Enter the book id: ");
            int bookId = scanner.nextInt();
            scanner.nextLine();
            borrowController.returnBook(bookId);
            System.out.println("The book with the id " + bookId + " is returned");
        } catch (Exception e) {
            System.out.println("Operation Failed: " + e.getMessage());
        }
    }

    /***
     * entry point to fetch all available books
     */
    private static void showAllAvailableBooks() {
        try {
            List<Book> availableBooks = bookController.showAllAvailableBooks();
            if (availableBooks.isEmpty()) {
                System.out.println("No available books");
            } else {
                System.out.println("Available books: ");
                for (Book book : availableBooks) {
                    System.out.println(book);
                }
            }

        } catch (Exception e) {
            System.out.println("Operation Failed: " + e.getMessage());
        }
    }

    /***
     * entry point to fetch all borrowed Records books
     */
    private static void showAllBorrowedBooks() {
        try {
            List<BorrowRecord> borrowedBooks = borrowController.showBorrowedBook();
            if (borrowedBooks.isEmpty()) {
                System.out.println("No borrowed Books...");
            } else {
                for (BorrowRecord record : borrowedBooks) {
                    System.out.println(record);
                }
            }
        } catch (Exception e) {
            System.out.println("Operation Failed: " + e.getMessage());
        }
    }

    /***
     * entry point to show books count based on its category
     */

    private static void countOfBooksByCategory() {
        try {
            Map<String, Long> bookCategoryCount = bookController.countOfBooksByCategory();
            if (bookCategoryCount.isEmpty()) {
                System.out.println("No books available...");
            } else {
                System.out.println("Book category and its count: ");
                bookCategoryCount.forEach((category, count) ->
                        System.out.println(category + " -> " + count)
                );
            }
        } catch (Exception e) {
            System.out.println("Operation Failed: " + e.getMessage());
        }
    }

    /***
     * entry point for the function to show top 3 borrowed books
     *
     */
    private static void topThreeBorrowedBooks() {
        try {

            Map<Integer, Long> topThreeBook = borrowController.topThreeBooks();
            if (topThreeBook.isEmpty()) {
                System.out.println("Borrowed book history is empty....");
            } else {
                topThreeBook.forEach((bookId, count) -> {
                    System.out.println(bookController.getBookById(bookId).getTitle() + " -> " + count);
                });
            }
        } catch (Exception e) {
            System.out.println("Operation Failed: " + e.getMessage());
        }
    }

    /***
     * entry point for the function to show students who borrowed two or more than that
     *
     */
    private static void borrowedStudent() {
        try {
            Map<String, Long> borrowedStudent = borrowController.borrowedStudents();
            if (borrowedStudent.isEmpty()) {
                System.out.println("No students borrowed 2 or more than this...");
            } else {
                System.out.println("List of students borrowed 2 or more than that: ");
                borrowedStudent.forEach((student, count) -> {
                    System.out.println(student + " borrowed " + count + " times.");
                });
            }
        } catch (Exception e) {
            System.out.println("Operation Failed: " + e.getMessage());
        }
    }


    /**
     * Entry point for the function to show the borrow records in the given date range
     *
     * @param scanner to get input from the users
     */
    private static void dateRangeBorrow(Scanner scanner) {
        System.out.println("Date format yyyy-MM-dd");

        try {
            System.out.print("Enter the start date: ");
            String startDate = scanner.nextLine();
            System.out.print("Enter the end date: ");
            String endDate = scanner.nextLine();

            Map<String, Integer> dateRangeBorrowRecords = borrowController.dateRangeBorrow(startDate, endDate);
            if (dateRangeBorrowRecords.isEmpty()) {
                System.out.println("No borrow records available in this date window...");
            } else {
                dateRangeBorrowRecords.forEach((key, value) -> {
                    System.out.println("Date: " + key + " Book: " + bookController.getBookById(value));
                });
            }
        } catch (Exception e) {
            System.out.println("Operation Failed: " + e.getMessage());
        }
    }


    /***
     * Entry point for the recentlyViewed books
     */
    private static  void recentlyViewed(){
        List<Book> recentlyViewedBooks = bookController.recentlyReviewed();
        if(recentlyViewedBooks.isEmpty()){
            System.out.println("No recently viewed book");
        }else{
            for (Book book: recentlyViewedBooks){
                System.out.println(book);
            }
        }

    }

}