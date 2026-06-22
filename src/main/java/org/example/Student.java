package org.example;

import java.util.ArrayList;
import java.util.List;

public class Student {

    private int studentId;
    private String name;
    private List<Book> borrowedBooks = new ArrayList<>();

    public Student(int studentId, String name) {
        this.studentId = studentId;
        this.name = name;
    }

    public void borrowBook(Book book){
        borrowedBooks.add(book);
    }

    public void returnBook(Book book){
        borrowedBooks.remove(book);
    }

    public List<Book> getBorrowedBooks(){
        return borrowedBooks;
    }

    public String getName(){
        return name;
    }
}
