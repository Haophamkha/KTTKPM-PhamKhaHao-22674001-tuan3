package org.example.Bai2_Library.Strategy_Search;

import org.example.Bai2_Library.Factory_Book.Book;

import java.util.List;

public class SearchContext {
    private SearchStrategy strategy;

    public void setStrategy(SearchStrategy s) {
        this.strategy = s;
    }

    public void executeSearch(List<Book> books) {
        strategy.search(books);
    }
}
