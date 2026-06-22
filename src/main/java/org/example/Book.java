package org.example;

public class Book {

    private int id;
    private String title;
    private String author;
    private boolean issued;

    public Book(int id, String title, String author) {

        if(title == null || title.isEmpty()){
            throw new IllegalArgumentException("Title cannot be empty");
        }

        this.id = id;
        this.title = title;
        this.author = author;
        this.issued = false;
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

    public boolean isIssued() {
        return issued;
    }

    public void setIssued(boolean issued) {
        this.issued = issued;
    }

    @Override
    public String toString() {
        return id + " | " + title + " | " + author;
    }
}