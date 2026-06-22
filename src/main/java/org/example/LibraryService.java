package org.example;

import java.util.ArrayList;
import java.util.List;

public class LibraryService {

    private List<Book> books = new ArrayList<>();

    public boolean addBook(Book book){

        for(Book b : books){
            if(b.getId() == book.getId()){
                return false;
            }
        }

        books.add(book);
        return true;
    }

    public boolean removeBook(int id){

        Book book = searchBook(id);

        if(book != null){
            books.remove(book);
            return true;
        }

        return false;
    }

    public Book searchBook(int id){

        for(Book book : books){
            if(book.getId() == id){
                return book;
            }
        }

        return null;
    }

    public boolean issueBook(int id, Student student){

        Book book = searchBook(id);

        if(book != null && !book.isIssued()){

            book.setIssued(true);
            student.borrowBook(book);

            return true;
        }

        return false;
    }

    public boolean returnBook(int id, Student student){

        Book book = searchBook(id);

        if(book != null && book.isIssued()){

            book.setIssued(false);
            student.returnBook(book);

            return true;
        }

        return false;
    }

    public int getTotalBooks(){
        return books.size();
    }

    public long getAvailableBooks(){

        return books.stream()
                .filter(b -> !b.isIssued())
                .count();
    }

    public long getIssuedBooks(){

        return books.stream()
                .filter(Book::isIssued)
                .count();
    }

    public List<Book> getAllBooks(){
        return books;
    }

    public void validateBookId(int id){

        if(id <= 0){
            throw new IllegalArgumentException("Invalid Book ID");
        }
    }

    public int[] getBookIds(){
        return new int[]{101,102,103};
    }
}
