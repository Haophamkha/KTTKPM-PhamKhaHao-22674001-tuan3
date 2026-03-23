package org.example.Bai2_Library.Factory_Book;

public class AudioBook implements Book {
    private String title;
    public AudioBook(String title) { this.title = title; }
    public String getInfo() { return "Audio: " + title; }
}