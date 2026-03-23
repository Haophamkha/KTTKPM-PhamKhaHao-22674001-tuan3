package org.example.Bai2_Library;

import org.example.Bai2_Library.Decorator_Borrow.BasicBorrow;
import org.example.Bai2_Library.Decorator_Borrow.Borrow;
import org.example.Bai2_Library.Decorator_Borrow.ExtendTime;
import org.example.Bai2_Library.Decorator_Borrow.SpecialEdition;
import org.example.Bai2_Library.Factory_Book.Book;
import org.example.Bai2_Library.Factory_Book.BookFactory;
import org.example.Bai2_Library.Observer_Notification.NotificationService;
import org.example.Bai2_Library.Observer_Notification.User;
import org.example.Bai2_Library.Singleton_Library.Library;
import org.example.Bai2_Library.Strategy_Search.SearchByTitle;
import org.example.Bai2_Library.Strategy_Search.SearchContext;



public class Main {
    public static void main(String[] args) {
        // Singleton
        Library lib = Library.getInstance();
        // Factory
        Book b1 = (Book) BookFactory.createBook("physical", "Java Basics");
        Book b2 = (Book) BookFactory.createBook("ebook", "Design Patterns");
        lib.addBook(b1);
        lib.addBook(b2);

        // Strategy
        SearchContext context = new SearchContext();
        context.setStrategy(new SearchByTitle());
        context.executeSearch(lib.getBooks());

        // Observer
        NotificationService service = new NotificationService();
        service.attach(new User("Alice"));
        service.attach(new User("Bob"));

        service.notifyObservers("New book added!");

        // Decorator
        Borrow borrow = new BasicBorrow();
        borrow = new ExtendTime(borrow);
        borrow = new SpecialEdition(borrow);

        System.out.println(borrow.borrow());
    }
}
