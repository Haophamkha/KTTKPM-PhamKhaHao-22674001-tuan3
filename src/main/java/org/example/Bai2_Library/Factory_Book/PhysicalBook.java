package org.example.Bai2_Library.Factory_Book;

public class PhysicalBook implements Book {
    private String title;
    public PhysicalBook(String title) { this.title = title; }
    public String getInfo() { return "Physical: " + title; }
}
