package com.example.library.service;

import com.example.library.entity.Book;
import java.util.List;

public interface BookService {

    Book saveBook(Book book);

    List<Book> getAllBooks();

    List<Book> findBooksByAuthorSorted(String author);

    List<Object[]> countBooksByAuthor();
}