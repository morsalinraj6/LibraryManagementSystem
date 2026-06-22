package org.example;

public class Main {

    public static void main(String[] args) {

        LibraryService library = new LibraryService();

        Student student =
                new Student(1,"Morsalin");

        library.addBook(
                new Book(101,
                        "Java Programming",
                        "James Gosling"));

        library.addBook(
                new Book(102,
                        "Data Structures",
                        "Mark Allen"));

        library.addBook(
                new Book(103,
                        "Software Testing",
                        "Roger Pressman"));

        System.out.println("Total Books : "
                + library.getTotalBooks());

        library.issueBook(101, student);

        System.out.println("Issued Books : "
                + library.getIssuedBooks());

        System.out.println("Available Books : "
                + library.getAvailableBooks());

        System.out.println("\nBorrowed Books:");

        for(Book book :
                student.getBorrowedBooks()){

            System.out.println(book);
        }
    }
}