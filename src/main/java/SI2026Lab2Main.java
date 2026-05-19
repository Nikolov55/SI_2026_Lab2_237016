import java.util.ArrayList;
import java.util.List;

class Book {
    private String title;
    private String author;
    private String genre;
    private boolean borrowed;

    public Book(String title, String author, String genre, boolean borrowed) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.borrowed = borrowed;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getGenre() {
        return genre;
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    public void setBorrowed(boolean borrowed) {
        this.borrowed = borrowed;
    }

    @Override
    public String toString() {
        return "Title: " + title + ", Author: " + author + ", Genre: " + genre + ", Borrowed: " + borrowed;
    }
}

public class SI2026Lab2Main {
    private List<Book> books;

    public SI2026Lab2Main(List<Book> books) {
        this.books = books;
    }

    public List<Book> searchBookByTitle(String title) {
        List<Book> result = new ArrayList<>();
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title) && !book.isBorrowed()) {
                result.add(book);
            }
        }
        if (result.isEmpty()) {
            return null;
        }
        return result;
    }

    public void borrowBook(String title, String author) {
        if (title.isEmpty() || author.isEmpty()) {
            throw new IllegalArgumentException("Title and author cannot be empty!");
        }
        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title) && book.getAuthor().equalsIgnoreCase(author) && !book.isBorrowed()) {
                book.setBorrowed(true);
                return;
            }
        }
    }

    public static void main(String[] args) {
        List<Book> books = new ArrayList<>();
        books.add(new Book("Clean Code", "Robert C. Martin", "Programming", false));
        books.add(new Book("Effective Java", "Joshua Bloch", "Programming", false));
        books.add(new Book("The Hobbit", "J.R.R. Tolkien", "Fantasy", true));
        books.add(new Book("1984", "George Orwell", "Dystopian", false));

        SI2026Lab2Main library = new SI2026Lab2Main(books);

        System.out.println("Searching for 'Clean Code':");
        List<Book> result = library.searchBookByTitle("Clean Code");
        if (result != null) {
            result.forEach(System.out::println);
        } else {
            System.out.println("No available books found.");
        }

        System.out.println("\nBorrowing 'Effective Java' by 'Joshua Bloch':");
        library.borrowBook("Effective Java", "Joshua Bloch");
        System.out.println("Borrowed successfully.");
    }
}
