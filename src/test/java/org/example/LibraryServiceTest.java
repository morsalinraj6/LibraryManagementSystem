package org.example;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class LibraryServiceTest {

    private LibraryService library;
    private Student student;

    @BeforeAll
    static void beforeAll() {
        System.out.println("===== All Tests Started =====");
    }

    @AfterAll
    static void afterAll() {
        System.out.println("===== All Tests Finished =====");
    }

    @BeforeEach
    void setUp() {
        library = new LibraryService();
        student = new Student(1, "Morsalin");
    }

    @AfterEach
    void tearDown() {
        System.out.println("Test Completed");
    }

    @Test
    void testAssertEquals() {

        library.addBook(
                new Book(101, "Java", "James")
        );

        assertEquals(1, library.getTotalBooks());
    }

    @Test
    void testAssertNotEquals() {

        assertNotEquals(5, library.getTotalBooks());
    }

    @Test
    void testAssertTrue() {

        assertTrue(
                library.addBook(
                        new Book(101, "Java", "James")
                )
        );
    }

    @Test
    void testAssertFalse() {

        library.addBook(
                new Book(101, "Java", "James")
        );

        assertFalse(
                library.addBook(
                        new Book(101, "Duplicate", "Author")
                )
        );
    }

    @Test
    void testAssertNull() {

        assertNull(
                library.searchBook(999)
        );
    }

    @Test
    void testAssertNotNull() {

        library.addBook(
                new Book(101, "Java", "James")
        );

        assertNotNull(
                library.searchBook(101)
        );
    }

    @Test
    void testAssertSame() {

        Book book = new Book(1, "Java", "James");
        Book sameBook = book;

        assertSame(book, sameBook);
    }

    @Test
    void testAssertNotSame() {

        Book b1 = new Book(1, "Java", "James");
        Book b2 = new Book(1, "Java", "James");

        assertNotSame(b1, b2);
    }

    @Test
    void testAssertThrows() {

        assertThrows(
                IllegalArgumentException.class,
                () -> library.validateBookId(-1)
        );
    }

    @Test
    void testAssertDoesNotThrow() {

        assertDoesNotThrow(
                () -> library.validateBookId(1)
        );
    }

    @Test
    void testAssertArrayEquals() {

        int[] expected = {101, 102, 103};

        assertArrayEquals(
                expected,
                library.getBookIds()
        );
    }

    @Test
    void testAssertTimeout() {

        assertTimeout(
                Duration.ofSeconds(2),
                () -> Thread.sleep(1000)
        );
    }

    @Test
    void testIssueBook() {

        library.addBook(
                new Book(10, "Java", "James")
        );

        assertTrue(
                library.issueBook(10, student)
        );
    }

    @Test
    void testReturnBook() {

        library.addBook(
                new Book(10, "Java", "James")
        );

        library.issueBook(10, student);

        assertTrue(
                library.returnBook(10, student)
        );
    }

    @Test
    void testDuplicateBookId() {

        library.addBook(
                new Book(1, "Java", "Author")
        );

        assertFalse(
                library.addBook(
                        new Book(1, "DSA", "Author")
                )
        );
    }

    @Test
    void testAvailableBooksCount() {

        library.addBook(
                new Book(1, "Java", "Author")
        );

        library.addBook(
                new Book(2, "DSA", "Author")
        );

        assertEquals(
                2,
                library.getAvailableBooks()
        );
    }

    @Test
    void testIssuedBooksCount() {

        library.addBook(
                new Book(1, "Java", "Author")
        );

        library.issueBook(1, student);

        assertEquals(
                1,
                library.getIssuedBooks()
        );
    }

}
