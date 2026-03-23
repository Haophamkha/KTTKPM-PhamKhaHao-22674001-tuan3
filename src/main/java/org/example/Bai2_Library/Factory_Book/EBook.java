package org.example.Bai2_Library.Factory_Book;

public class EBook implements Book {
    private String title;
    public EBook(String title) { this.title = title; }
    public String getInfo() { return "EBook: " + title; }
}