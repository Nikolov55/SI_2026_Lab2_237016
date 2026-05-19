import org.junit.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.Assert.*;

public class SI2026Lab2Test {

    // =====================================================================
    // Task 5: Every Statement criterion for searchBookByTitle
    // =====================================================================
    @Test
    public void searchBookEveryStatementTest() {
        // Test 1: Book with matching title exists and is NOT borrowed
        // Covers: result init, loop (true), if condition (true), result.add, loop (false), isEmpty (false), return result
        List<Book> books1 = new ArrayList<>();
        books1.add(new Book("Clean Code", "Robert C. Martin", "Programming", false));
        SI2026Lab2Main library1 = new SI2026Lab2Main(books1);
        List<Book> result1 = library1.searchBookByTitle("Clean Code");
        assertNotNull(result1);
        assertEquals(1, result1.size());

        // Test 2: Book with matching title exists but is BORROWED (result stays empty)
        // Covers: result init, loop (true), if condition (false), loop (false), isEmpty (true), return null
        List<Book> books2 = new ArrayList<>();
        books2.add(new Book("Clean Code", "Robert C. Martin", "Programming", true));
        SI2026Lab2Main library2 = new SI2026Lab2Main(books2);
        List<Book> result2 = library2.searchBookByTitle("Clean Code");
        assertNull(result2);
    }

    // =====================================================================
    // Task 7: Every Branch criterion for borrowBook
    // =====================================================================
    @Test
    public void borrowBookEveryBranchTest() {
        List<Book> books = new ArrayList<>();
        books.add(new Book("Clean Code", "Robert C. Martin", "Programming", false));
        SI2026Lab2Main library = new SI2026Lab2Main(books);

        // Test 1: title is empty -> if (isEmpty || isEmpty) = TRUE -> throws exception
        try {
            library.borrowBook("", "Robert C. Martin");
            fail("Expected IllegalArgumentException");
        } catch (IllegalArgumentException e) {
            // Branch TRUE of first if: correctly thrown
        }

        // Test 2: valid inputs but book NOT in library -> loop exits without match (loop TRUE then FALSE, inner if FALSE)
        library.borrowBook("Effective Java", "Joshua Bloch");
        // no exception thrown, book simply not found

        // Test 3: book found -> inner if = TRUE -> setBorrowed(true), return
        library.borrowBook("Clean Code", "Robert C. Martin");
        assertTrue(books.get(0).isBorrowed());
    }

    // =====================================================================
    // Task 9a: Multiple Condition for searchBookByTitle
    // Condition: book.getTitle().equalsIgnoreCase(title) && !book.isBorrowed()
    // A = title matches,  B = !isBorrowed()
    // =====================================================================
    @Test
    public void searchBookMultipleConditionTest() {
        // A=T, B=T: title matches, not borrowed -> condition TRUE -> book added to result
        List<Book> books1 = new ArrayList<>();
        books1.add(new Book("Clean Code", "Robert C. Martin", "Programming", false));
        List<Book> r1 = new SI2026Lab2Main(books1).searchBookByTitle("Clean Code");
        assertNotNull(r1);
        assertEquals(1, r1.size());

        // A=T, B=F: title matches, but borrowed -> condition FALSE -> not added -> null
        List<Book> books2 = new ArrayList<>();
        books2.add(new Book("Clean Code", "Robert C. Martin", "Programming", true));
        List<Book> r2 = new SI2026Lab2Main(books2).searchBookByTitle("Clean Code");
        assertNull(r2);

        // A=F, B=T: title does NOT match, not borrowed -> condition FALSE -> null
        List<Book> books3 = new ArrayList<>();
        books3.add(new Book("Effective Java", "Joshua Bloch", "Programming", false));
        List<Book> r3 = new SI2026Lab2Main(books3).searchBookByTitle("Clean Code");
        assertNull(r3);

        // A=F, B=F: title does NOT match, and is borrowed -> condition FALSE -> null
        List<Book> books4 = new ArrayList<>();
        books4.add(new Book("Effective Java", "Joshua Bloch", "Programming", true));
        List<Book> r4 = new SI2026Lab2Main(books4).searchBookByTitle("Clean Code");
        assertNull(r4);
    }

    // =====================================================================
    // Task 9b: Multiple Condition for borrowBook
    // Condition: title.isEmpty() || author.isEmpty()
    // A = title.isEmpty(),  B = author.isEmpty()
    // =====================================================================
    @Test
    public void borrowBookMultipleConditionTest() {
        List<Book> books = new ArrayList<>();
        books.add(new Book("Clean Code", "Robert C. Martin", "Programming", false));
        SI2026Lab2Main library = new SI2026Lab2Main(books);

        // A=T, B=T: both empty -> OR = TRUE -> throws
        try {
            library.borrowBook("", "");
            fail("Expected exception");
        } catch (IllegalArgumentException e) { /* expected */ }

        // A=T, B=F: title empty, author not empty -> OR = TRUE -> throws
        try {
            library.borrowBook("", "Robert C. Martin");
            fail("Expected exception");
        } catch (IllegalArgumentException e) { /* expected */ }

        // A=F, B=T: title not empty, author empty -> OR = TRUE -> throws
        try {
            library.borrowBook("Clean Code", "");
            fail("Expected exception");
        } catch (IllegalArgumentException e) { /* expected */ }

        // A=F, B=F: neither empty -> OR = FALSE -> proceeds normally
        library.borrowBook("Clean Code", "Robert C. Martin");
        assertTrue(books.get(0).isBorrowed());
    }
}
