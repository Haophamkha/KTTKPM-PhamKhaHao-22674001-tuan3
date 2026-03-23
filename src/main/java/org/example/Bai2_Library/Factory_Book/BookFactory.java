package org.example.Bai2_Library.Factory_Book;

public class BookFactory {
    public static Book createBook(String type, String title) {
        switch (type) {
            case "physical": return new PhysicalBook(title);
            case "ebook": return new EBook(title);
            case "audio": return new AudioBook(title);
            default: throw new IllegalArgumentException("Invalid type");
        }
    }
}
