package org.example.Bai2_Library.Strategy_Search;

import org.example.Bai2_Library.Factory_Book.Book;

import java.util.List;

public interface SearchStrategy {
    void search(List<Book> books);
}