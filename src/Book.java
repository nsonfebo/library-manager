import java.sql.SQLOutput;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Book {
    private  String title;
    private  String author;
    private  String isbn;
    private  int publicationyear;
    private  String genre;
    private  BorrowingHistory borrowingHistory;

    public  Book(String title, String author, String isbn, int publicationyear, String genre,BorrowingHistory borrowingHistory) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publicationyear = publicationyear;
        this.genre = genre;
        this.borrowingHistory = borrowingHistory;
    }


    public  Book(String title, String author, String isbn, int publicationyear, String genre) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publicationyear = publicationyear;
        this.genre = genre;
    }

    public  String getTitle() {
        return title;
    }

    public  void setTitle(String title) {

        this.title = title;
    }

    public  String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
    public String getIsbn() {

        return isbn;
    }
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
    public int getPublicationYear() {
        return this.publicationyear;
    }
    public void setPublicationYear(int publicationYear) {
        this.publicationyear = publicationYear;
    }
    public String getGenre() {
        return genre;
    }
    public void setGenre(String genre) {
        this.genre = genre;
    }

    BorrowingHistory getBorrowingHistory() {
        return borrowingHistory;
    }
    @Override
    public String toString() {
        return String.format("Title: %s, Author: %s, ISBN: %s, Year: %d, Genre: %s",
                title, author, isbn, publicationyear, genre);
    }
}

 class BorrowingHistory {
    private class Node {
        String borrower;
        String borrowDate;
        Node next;

        Node(String borrower, String borrowDate) {
            this.borrower = borrower;
            this.borrowDate = borrowDate;
            this.next = null;
        }
    }

    private Node head;

    public BorrowingHistory() {

        head = null;
    }

    public void addBorrower(String borrower, String borrowDate) {
        Node newNode = new Node(borrower, borrowDate);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
    }

    public List<String> getBorrowers() {
        List<String> borrowers = new ArrayList<>();
        Node current = head;
        while (current != null) {
            borrowers.add("Borrower: " + current.borrower + " | Date: " + current.borrowDate);
            current = current.next;
        }
        return borrowers;

    }

    public void displayHistory() {
        if (head == null) {
            System.out.println("No borrowing history available.");
            return;
        }
        System.out.println("Borrowing History:");
        Node current = head;
        int count = 1;
        while (current != null) {
            System.out.println(count + "." + current.borrower + " - " + current.borrowDate);
            current = current.next;
            count++;
        }

    }
}

     class ActivityStack {
        private List<String> stack;
        private int maxSize;

        public ActivityStack(int maxSize) {
            this.stack = new ArrayList<>();
            this.maxSize = maxSize;
        }

        public void push(String activity) {
            stack.add(activity);
            if (stack.size() > maxSize) {
                stack.remove(0);

            }
        }

        public String pop() {
            if (!stack.isEmpty()) {
                return stack.remove(stack.size() - 1);
            }
            return null;
        }

        public String peek() {
            if (!stack.isEmpty()) {
                return stack.get(stack.size() - 1);
            }
            return null;
        }


        public boolean isEmpty() {
            return stack.isEmpty();
        }

        public void displayRecentActivities() {
            if (stack.isEmpty()) {
                System.out.println("No recent activities.");
                return;
            }
            System.out.println("Recent Activities (most recent first):");
            for (int i = stack.size() - 1; i >= 0; i--) {
                System.out.println((stack.size() - i) + ". " + stack.get(i));
            }
        }

        public int size() {
            return stack.size();
        }
    }

    class LibraryManager {
        private Book[] books;
        private int bookCount;
        private ActivityStack activityStact;
        private int capacity;

        public LibraryManager(int capacity) {
            this.capacity = capacity;
            this.books = new Book[capacity];
            this.bookCount = 0;
            this.activityStact = new ActivityStack(10);
        }

        public boolean addBook(Book book) {
            if (bookCount >= capacity) {
                System.out.println("Library is full! cannot add more books.");
                return false;
            }
            for (int i = 0; i < bookCount; i++) {
                if (books[i].getIsbn().equals(book.getIsbn())) {
                    System.out.println("Book with ISBN" + book.getIsbn() + " already exists!");

                    return false;
                }
            }
            books[bookCount] = book;
            bookCount++;
            activityStact.push("Added book: " + book.getTitle());
            return true;
        }

        public boolean removeBook(String isbn) {
            for (int i = 0; i < bookCount; i++) {
                if (books[i].getIsbn().equals(isbn)) {
                    activityStact.push("removed book: " + books[i].getTitle());

                    for (int j = i; j < bookCount - 1; j++) {
                        books[j] = books[j + 1];
                    }
                    books[bookCount - 1] = null;
                    bookCount--;
                    return true;
                }
            }
            return false;
        }

        public boolean updateBook(String isbn, String title, String author, int year, String genre) {
            for (int i = 0; i < bookCount; i++) {
                if (books[i].getIsbn().equals(isbn)) {
                    Book book = books[i];
                    activityStact.push("Updated book: " + book.getTitle());
                    book.setTitle(title);
                    book.setAuthor(author);
                    book.setPublicationYear(year);
                    book.setGenre(genre);
                    return true;
                }
            }
            return false;

        }

        public void displayAllBooks() {
            if (bookCount == 0) {
                System.out.println("No books in the library.");
                return;
            }
            System.out.println("\n=== Library Books(" + bookCount + " books) ===");
            for (int i = 0; i < bookCount; i++) {
                System.out.println((i + 1) + ". " + books[i]);
            }
        }

        public Book linearSearchByTitle(String title) {
            for (int i = 0; i < bookCount; i++) {
                if (books[i].getTitle().equalsIgnoreCase(title)) {
                    activityStact.push("Linar search by title: " + title);
                    return books[i];
                }
            }
            return null;
        }

        public Book linearSearchByAuthor(String author) {
            for (int i = 0; i < bookCount; i++) {
                if (books[i].getAuthor().equalsIgnoreCase(author)) {
                    activityStact.push("Linar search by author: " + author);
                    return books[i];
                }
            }
            return null;
        }

        public Book linearSearchByISBN(String isbn) {
            for (int i = 0; i < bookCount; i++) {
                if (books[i].getIsbn().equalsIgnoreCase(isbn)) {
                    activityStact.push("Linear search by ISBN: " + isbn);
                    return books[i];
                }
            }
            return null;
        }

        public Book binarySearchByTitle(String title) {
            bubbleSortByTitle();

            int left = 0;
            int right = bookCount - 1;

            while (left <= right) {
                int mid = left + (right - left) / 2;
                int comparison = books[mid].getTitle().compareToIgnoreCase(title);

                if (comparison == 0) {
                    activityStact.push("Binary search by title: " + title);
                    return books[mid];
                } else if(comparison < 0) {
                    left = mid + 1;
                } else{
                    right = mid - 1;
                }
            }
            return null;
        }

        public void bubbleSortByTitle() {
            for (int i = 0; i < bookCount - 1; i++) {
                for (int j = 0; j < bookCount - i - 1; j++) {
                    if (books[j].getTitle().compareToIgnoreCase(books[j + 1].getTitle()) > 0) {
                        Book temp = books[j];
                        books[j] = books[j + 1];
                        books[j + 1] = temp;
                    }
                }
            }
            activityStact.push("Bubble sort by title");
        }

        public void selectionSortByAuthor() {
            for (int i = 0; i < bookCount - 1; i++) {
                int minIndex = i;
                for (int j = i + 1; j < bookCount; j++) {
                    if (books[j].getAuthor().compareToIgnoreCase(books[minIndex].getAuthor()) < 0) {
                        minIndex = j;
                    }
                }
                Book temp = books[minIndex];
                books[minIndex] = books[i];
                books[i] = temp;
            }
            activityStact.push("Selection sort by author");
        }

        public void quickSortByPublicationYear() {
            quickSort(0, bookCount - 1);
            activityStact.push("Quick sort by publication year");
        }

        private void quickSort(int low, int high) {
            if (low < high) {
                int pi = partition(low, high);
                quickSort(low, pi - 1);
                quickSort(pi + 1, high);
            }
        }

        private int partition(int low, int high) {
            int pivot = books[high].getPublicationYear();
            int i = (low - 1);

            for (int j = low; j < high; j++) {
                if (books[j].getPublicationYear() < pivot) {
                    i++;
                    Book temp = books[i];
                    books[i] = books[j];
                    books[j] = temp;
                }
            }
            Book temp = books[i + 1];
            books[i + 1] = books[high];
            books[high] = temp;

            return i + 1;
        }

        public void borrowBook(String isbn, String borrowerName, String borrowDate) {
            for (int i = 0; i < bookCount; i++) {
                if (books[i].getIsbn().equals(isbn)) {
                    books[i].getBorrowingHistory().addBorrower(borrowerName, borrowDate);
                    activityStact.push("Book borrowed: " + books[i].getTitle() + " by " + borrowerName);
                    System.out.println("Book successfully borrowed!");
                    return;
                }
            }
            System.out.println("Book not found with ISBN: " + isbn);
        }

        public void viewBorrowingHistory(String isbn) {
            for (int i = 0; i < bookCount; i++) {
                if (books[i].getIsbn().equals(isbn)) {
                    System.out.println("\nBorrowing history for: " + books[i].getTitle());
                    books[i].getBorrowingHistory().displayHistory();
                    return;
                }
            }
            System.out.println("Book not found with ISBN: " + isbn);
        }

        public ActivityStack getActivityStack() {
            return activityStact;
        }

        public Book[] getBooks() {
            return Arrays.copyOf(books, bookCount);
        }

        public int getBookCount() {
            return bookCount;
        }
    }

    class LibraryUI {
        private LibraryManager libraryManager;
        private Scanner scanner;

        public LibraryUI(int capacity) {
            libraryManager = new LibraryManager(capacity);
            scanner = new Scanner(System.in);
            initializeSampleData();
        }

        private void initializeSampleData() {
            libraryManager.addBook(new Book("The Great Gatsby","F. Scoott Fitzgerald","9780743273565", 1925,"Fiction"));

            libraryManager.addBook(new Book("To Kill a Mockingbird", "Harper Lee","9780061120084",1960, "Fiction"));

            libraryManager.addBook(new Book("1984", "George Orwell","9780451524935",1949,"Dystopian"));

            libraryManager.addBook(new Book("Pride and Prejudice","jane Austen","9781503290563",1813,"Romance"));

            libraryManager.addBook(new Book("The Hobbit","J.R.R. Tolkien","9780547928227",1937,"Fantasy"));

            libraryManager.borrowBook("9780743273565", "John Doe", "2024-01-15");
            libraryManager.borrowBook("9780743273565", "Alice Smith", "2024-02-20");
            libraryManager.borrowBook("9780061120084", "Bob Johnson", "2024-03-10");
        }
        public void start() {
            System.out.println("=== Library Management System ===");
            while (true) {
                displayMenu();
                int choice = getIntInput("Enter your choice: ");
                switch (choice) {
                    case 1:
                        addBook();
                        break;
                    case 2:
                        removeBook();
                        break;
                    case 3:
                        updateBook();
                        break;
                    case 4:
                        libraryManager.displayAllBooks();
                        break;
                    case 5:
                        searchMenu();
                        break;
                    case 6:
                        sortMenu();
                        break;
                    case 7:
                        borrowBook();
                        break;
                    case 8:
                        viewBorrowingHistory();
                        break;
                    case 9:
                        libraryManager.getActivityStack().displayRecentActivities();
                        break;
                    case 10:
                        System.out.println("Thank you for using the Library Management System!");
                        scanner.close();
                        return;
                    default:
                        System.out.println("Invalid choice! Please try again.");


                }
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
        private void displayMenu() {
            System.out.println("\n=== Main Menu ===");
            System.out.println("1. Add a new book");
            System.out.println("2. Remove a book");
            System.out.println("3. Update book details");
            System.out.println("4. Display all books");
            System.out.println("5. Search for a book");
            System.out.println("6. Sort books");
            System.out.println("7. Borrow a book");
            System.out.println("8. View borrowing history");
            System.out.println("9. View recent activities");
            System.out.println("10. Exit");
        }
        private void addBook() {
            System.out.println("\n=== add New Book ===");
            System.out.print("Enter title: ");
            String title = scanner.nextLine();

            System.out.print("Enter author: ");
            String author = scanner.nextLine();

            System.out.print("Enter ISBN: ");
            String isbn = scanner.nextLine();


            int year = getIntInput("Enter new publication year: ");

            System.out.print("Enter genre: ");
            String genre = scanner.nextLine();

            Book book = new Book(title, author, isbn, year, genre);

            if (libraryManager.addBook(book)) {
                System.out.println("Book added successfully!");
            } else {
                System.out.println("Failed to add book.");
            }
        }
        private void removeBook() {
            System.out.println("\n=== Remove Book ===");
            System.out.print("Enter ISBN of the book to remove:");
            String isbn = scanner.nextLine();
            if (libraryManager.removeBook(isbn)) {
                System.out.println("Book removed successfully!");
            } else {
                System.out.println("Book not found with ISBN: " + isbn);
            }
        }
        private void updateBook() {
            System.out.println("\n=== Update Book ===");
            System.out.print("Enter ISBN of the book to update: ");
            String isbn = scanner.nextLine();
            System.out.print("Enter new title: ");
            String title = scanner.nextLine();
            System.out.print("Enter new author: ");
            String author = scanner.nextLine();

            int year = getIntInput("Enter new publication year: ");

            System.out.print("Enter new genre: ");
            String genre = scanner.nextLine();
            if (libraryManager.updateBook(isbn, title, author, year, genre)) {
                System.out.println("Book updated successfully!");
            } else {
                System.out.println("Book not found with ISBN: " + isbn);
            }

        }
        private void searchMenu() {
            System.out.println("\n=== Search Menu ===");
            System.out.println("1. Linear Search by Title");
            System.out.println("2. Linear Search by Author");
            System.out.println("3. Linear Search by ISBN");
            System.out.println("4. Binary Search by Title");
            System.out.println("5.Back to Main Menu");

            int choice = getIntInput("Enter your choice: ");
            switch (choice) {
                case 1:
                    System.out.print("Enter title to search: ");
                    Book book1 = libraryManager.linearSearchByTitle(scanner.nextLine());
                    displaySearchResult(book1);
                    break;
                case 2:
                    System.out.print("Enter author to search: ");
                    Book book2 = libraryManager.linearSearchByAuthor(scanner.nextLine());
                    displaySearchResult(book2);
                    break;
                case 3:
                    System.out.print("Enter ISBN to search: ");
                    Book book3 = libraryManager.linearSearchByISBN(scanner.nextLine());
                    displaySearchResult(book3);
                    break;
                case 4:
                    System.out.print("Enter title to search: ");
                    Book book4 = libraryManager.binarySearchByTitle(scanner.nextLine());
                    displaySearchResult(book4);
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
        private void displaySearchResult(Book book) {
            if (book != null) {
                System.out.println("\nBook found:");
                System.out.println(book);
            } else {
                System.out.println("Book not found!");
            }
        }

        private void sortMenu() {
            System.out.println("\n=== Sort Menu ===");
            System.out.println("1. Bubble Sort by Title");
            System.out.println("2. Selection sort by Author");
            System.out.println("3. Quick Sort by Publication Year");
            System.out.println("4. Back to Main Menu");

            int choice = getIntInput("Enter your choice: ");
            switch (choice) {
                case 1:
                    libraryManager.bubbleSortByTitle();
                    System.out.println("Books sorted by title using Bubble Sort!");
                    libraryManager.displayAllBooks();
                    break;
                case 2:
                    libraryManager.selectionSortByAuthor();
                    System.out.println("Books sorted by author using Quick Sort!");
                    libraryManager.displayAllBooks();
                    break;
                case 3:
                    libraryManager.quickSortByPublicationYear();
                    System.out.println("Books sorted by publication year using Quick Sort!");
                    libraryManager.displayAllBooks();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
        private void borrowBook() {
            System.out.println("\n=== Borrow Book ===");
            System.out.print("Enter ISBN of the book to borrow:");
            String isbn = scanner.nextLine();
            System.out.print("Enter borrower name: ");
            String borrower = scanner.nextLine();

            System.out.print("Enter borrow date (YYYY-MM-DD): ");
            String date = scanner.nextLine();

            libraryManager.borrowBook(isbn, borrower, date);
        }
        private void viewBorrowingHistory() {
            System.out.println("\n=== View Borrowing History ===");
            System.out.print("Enter ISBN of the book: ");
            String isbn = scanner.nextLine();

            libraryManager.viewBorrowingHistory(isbn);
        }
        private int getIntInput(String prompt) {
            while (true) {
                try {
                    System.out.print(prompt);
                    int value = Integer.parseInt(scanner.nextLine());
                    return value;
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input! Please enter a number.");
                }
            }
        }
    }




