import org.junit.Test;
import java.util.List;
import static org.junit.Assert.*;

public class SI2026Lab2Test {

    // =========================================================================
    // Барање 5 — Every Statement критериум за searchBookByTitle
    // Минимален број тест случаи: 3
    // =========================================================================
    @Test
    public void searchBookEveryStatementTest() {
        // Тест 1: Празен наслов → фрла IllegalArgumentException
        // Покрива: if(title.isEmpty()) [TRUE], throw IllegalArgumentException
        Library lib1 = new Library();
        lib1.addBook(new Book("Clean Code", "Robert C. Martin", "Programming"));
        try {
            lib1.searchBookByTitle("");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertEquals("Invalid title", e.getMessage());
        }

        // Тест 2: Книга постои и НЕ е изнајмена → враќа листа
        // Покрива: if(isEmpty)[FALSE], results=new ArrayList, for[TRUE], if(matches&&!borrowed)[TRUE],
        //          results.add, for[FALSE], if(results.isEmpty())[FALSE], return results
        Library lib2 = new Library();
        lib2.addBook(new Book("Clean Code", "Robert C. Martin", "Programming"));
        List<Book> result2 = lib2.searchBookByTitle("Clean Code");
        assertNotNull(result2);
        assertEquals(1, result2.size());

        // Тест 3: Книга постои но е изнajмена → враќа null
        // Покрива: if(matches&&!borrowed)[FALSE], if(results.isEmpty())[TRUE], return null
        Library lib3 = new Library();
        Book borrowedBook = new Book("Clean Code", "Robert C. Martin", "Programming");
        borrowedBook.setBorrowed(true);
        lib3.addBook(borrowedBook);
        List<Book> result3 = lib3.searchBookByTitle("Clean Code");
        assertNull(result3);
    }

    // =========================================================================
    // Барање 7 — Every Branch критериум за borrowBook
    // Минимален број тест случаи: 4
    // =========================================================================
    @Test
    public void borrowBookEveryBranchTest() {
        // Тест 1: Празен наслов → фрла IllegalArgumentException
        // Гранка: if(isEmpty||isEmpty) = TRUE
        Library lib1 = new Library();
        lib1.addBook(new Book("Clean Code", "Robert C. Martin", "Programming"));
        try {
            lib1.borrowBook("", "Robert C. Martin");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            assertEquals("Invalid search query", e.getMessage());
        }

        // Тест 2: Книгата не постои во библиотеката → фрла RuntimeException "Book not found"
        // Гранки: if(isEmpty) = FALSE, for[TRUE], outer if[FALSE], for[FALSE], throw "not found"
        Library lib2 = new Library();
        lib2.addBook(new Book("Effective Java", "Joshua Bloch", "Programming"));
        try {
            lib2.borrowBook("Clean Code", "Robert C. Martin");
            fail("Expected RuntimeException");
        } catch (RuntimeException e) {
            assertEquals("Book not found", e.getMessage());
        }

        // Тест 3: Книгата постои и НЕ е изнajмена → позajмена успешно
        // Гранки: if(isEmpty) = FALSE, for[TRUE], outer if[TRUE], inner if(!borrowed)[TRUE], setBorrowed
        Library lib3 = new Library();
        Book book3 = new Book("Clean Code", "Robert C. Martin", "Programming");
        lib3.addBook(book3);
        lib3.borrowBook("Clean Code", "Robert C. Martin");
        assertTrue(book3.isBorrowed());

        // Тест 4: Книгата постои но е веќе изнajмена → фрла RuntimeException "already borrowed"
        // Гранки: if(isEmpty) = FALSE, for[TRUE], outer if[TRUE], inner if(!borrowed)[FALSE], throw "already borrowed"
        Library lib4 = new Library();
        Book book4 = new Book("Clean Code", "Robert C. Martin", "Programming");
        book4.setBorrowed(true);
        lib4.addBook(book4);
        try {
            lib4.borrowBook("Clean Code", "Robert C. Martin");
            fail("Expected RuntimeException");
        } catch (RuntimeException e) {
            assertEquals("Book is already borrowed.", e.getMessage());
        }
    }

    // =========================================================================
    // Барање 9а — Multiple Condition за searchBookByTitle
    // Услов: book.getTitle().equalsIgnoreCase(title) && !book.isBorrowed()
    // A = наслов се совпаѓа,  B = книгата не е изнajмена
    // Минимален број тест случаи: 4
    // =========================================================================
    @Test
    public void searchBookMultipleConditionTest() {
        // A=T, B=T → услов TRUE → книга се додава → враќа листа
        Library lib1 = new Library();
        lib1.addBook(new Book("Clean Code", "Robert C. Martin", "Programming"));
        List<Book> r1 = lib1.searchBookByTitle("Clean Code");
        assertNotNull(r1);
        assertEquals(1, r1.size());

        // A=T, B=F → услов FALSE → не се додава → враќа null
        Library lib2 = new Library();
        Book book2 = new Book("Clean Code", "Robert C. Martin", "Programming");
        book2.setBorrowed(true);
        lib2.addBook(book2);
        List<Book> r2 = lib2.searchBookByTitle("Clean Code");
        assertNull(r2);

        // A=F, B=T → услов FALSE → не се додава → враќа null
        Library lib3 = new Library();
        lib3.addBook(new Book("Effective Java", "Joshua Bloch", "Programming"));
        List<Book> r3 = lib3.searchBookByTitle("Clean Code");
        assertNull(r3);

        // A=F, B=F → услов FALSE → не се додава → враќа null
        Library lib4 = new Library();
        Book book4 = new Book("Effective Java", "Joshua Bloch", "Programming");
        book4.setBorrowed(true);
        lib4.addBook(book4);
        List<Book> r4 = lib4.searchBookByTitle("Clean Code");
        assertNull(r4);
    }

    // =========================================================================
    // Барање 9б — Multiple Condition за borrowBook
    // Услов: title.isEmpty() || author.isEmpty()
    // A = title.isEmpty(),  B = author.isEmpty()
    // Минимален број тест случаи: 4
    // =========================================================================
    @Test
    public void borrowBookMultipleConditionTest() {
        Library lib = new Library();
        Book book = new Book("Clean Code", "Robert C. Martin", "Programming");
        lib.addBook(book);

        // A=T, B=T → OR = TRUE → фрла IllegalArgumentException
        try {
            lib.borrowBook("", "");
            fail("Expected exception");
        } catch (IllegalArgumentException e) { /* expected */ }

        // A=T, B=F → OR = TRUE → фрла IllegalArgumentException
        try {
            lib.borrowBook("", "Robert C. Martin");
            fail("Expected exception");
        } catch (IllegalArgumentException e) { /* expected */ }

        // A=F, B=T → OR = TRUE → фрла IllegalArgumentException
        try {
            lib.borrowBook("Clean Code", "");
            fail("Expected exception");
        } catch (IllegalArgumentException e) { /* expected */ }

        // A=F, B=F → OR = FALSE → се продолжува нормално, книгата е позajмена
        lib.borrowBook("Clean Code", "Robert C. Martin");
        assertTrue(book.isBorrowed());
    }
}
