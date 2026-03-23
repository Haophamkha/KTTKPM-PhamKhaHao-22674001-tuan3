package org.example.Bai2_Library.Strategy_Search;

import org.example.Bai2_Library.Factory_Book.Book;

import java.util.List;

public class SearchByTitle implements SearchStrategy {
    @Override
    public void search(List<Book> books) {
        System.out.println("Search by Title");
        for (Book b : books) System.out.println(b.getInfo());
    }



}