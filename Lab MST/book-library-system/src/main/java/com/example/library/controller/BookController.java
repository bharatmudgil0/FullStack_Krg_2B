package com.example.library.controller;

import com.example.library.entity.Book;
import com.example.library.service.BookService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public Book addBook(@RequestBody Book book) {
        return bookService.saveBook(book);
    }

    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    @GetMapping("/author")
    public List<Book> findBooksByAuthor(@RequestParam String author) {
        return bookService.findBooksByAuthorSorted(author);
    }

    @GetMapping("/count")
    public List<Object[]> countBooksByAuthor() {
        return bookService.countBooksByAuthor();
    }
}