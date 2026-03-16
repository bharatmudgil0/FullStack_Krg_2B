package com.example.library.repository;

import com.example.library.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    // Find books by author sorted by price descending
    List<Book> findByAuthorOrderByPriceDesc(String author);

    // Count number of books written by each author
    @Query("SELECT b.author, COUNT(b) FROM Book b GROUP BY b.author")
    List<Object[]> countBooksByAuthor();
}