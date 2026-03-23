package org.example.Bai2_Library.Strategy_Search;

import org.example.Bai2_Library.Factory_Book.Book;

import java.util.List;

public class SearchByCategory implements SearchStrategy {
    @Override
    public void search(List<Book> books) {
        System.out.println("Search by Category");
    }
}
