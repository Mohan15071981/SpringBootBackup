package com.momessagng.springsecurity;

public class Course {
    private String id;

    public String getBook() {
        return book;
    }

    public void setBook(String book) {
        this.book = book;
    }

    private String book;

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    private String author;

    @Override
    public String toString() {
        return "Course{}";
    }

    public Course(String id, String book, String author) {
       this.id=id;
        this.book=book;
        this.author=author;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
