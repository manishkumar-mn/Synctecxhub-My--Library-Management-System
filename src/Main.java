
import java.io.*;
import java.util.*;

class Book implements Serializable {
    private int id;
    private String title;
    private String author;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public void display() {
        System.out.println("Book ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("---------------------------");
    }
}

class Library_Management_System {

    private static final String FILE_NAME = "library.dat";

    private ArrayList<Book> books = new ArrayList<>();

    private Scanner sc = new Scanner(System.in);

    // Load books from file
    @SuppressWarnings("unchecked")
    public void loadBooks() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (ObjectInputStream in =
                     new ObjectInputStream(new FileInputStream(file))) {

            books = (ArrayList<Book>) in.readObject();

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading books: " + e.getMessage());
        }
    }

    // Save books to file
    public void saveBooks() {
        try (ObjectOutputStream out =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {

            out.writeObject(books);

        } catch (IOException e) {
            System.out.println("Error saving books: " + e.getMessage());
        }
    }

    // Add a book
    public void addBook() {
        System.out.print("Enter Book ID: ");

        int id = readInt();

        if (id <= 0) {
            System.out.println("Book ID must be positive!");
            return;
        }

        for (Book b : books) {
            if (b.getId() == id) {
                System.out.println("Book ID already exists!");
                return;
            }
        }

        System.out.print("Enter Book Title: ");
        String title = sc.nextLine().trim();

        System.out.print("Enter Author Name: ");
        String author = sc.nextLine().trim();

        if (title.isEmpty() || author.isEmpty()) {
            System.out.println("Title and author cannot be empty!");
            return;
        }

        books.add(new Book(id, title, author));
        saveBooks();

        System.out.println("Book added successfully!");
    }

    // Display all books
    public void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available!");
            return;
        }

        System.out.println("\n===== ALL BOOKS =====");

        for (Book b : books) {
            b.display();
        }
    }

    // Search book
    public void searchBook() {
        System.out.print("Enter Book ID to search: ");

        int id = readInt();

        for (Book b : books) {
            if (b.getId() == id) {
                System.out.println("\nBook Found!");
                b.display();
                return;
            }
        }

        System.out.println("Book not found!");
    }

    // Remove book
    public void removeBook() {
        System.out.print("Enter Book ID to remove: ");

        int id = readInt();

        Iterator<Book> iterator = books.iterator();

        while (iterator.hasNext()) {
            Book b = iterator.next();

            if (b.getId() == id) {
                iterator.remove();
                saveBooks();

                System.out.println("Book removed successfully!");
                return;
            }
        }

        System.out.println("Book not found!");
    }

    // Safely read integer input
    private int readInt() {
        while (true) {
            try {
                int value = Integer.parseInt(sc.nextLine().trim());
                return value;
            } catch (NumberFormatException e) {
                System.out.print("Invalid input! Enter a number: ");
            }
        }
    }

    // Main menu
    public void menu() {
        int choice;

        loadBooks();

        while (true) {
            System.out.println("\n================================");
            System.out.println("    LIBRARY MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Remove Book");
            System.out.println("5. Exit");
            System.out.println("================================");

            System.out.print("Enter your choice: ");

            choice = readInt();

            switch (choice) {
                case 1:
                    addBook();
                    break;

                case 2:
                    displayBooks();
                    break;

                case 3:
                    searchBook();
                    break;

                case 4:
                    removeBook();
                    break;

                case 5:
                    saveBooks();
                    System.out.println("Thank you for using Library Management System!");
                    return;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    public static void main(String[] args) {
        Library_Management_System library =
                new Library_Management_System();

        library.menu();
    }
}
