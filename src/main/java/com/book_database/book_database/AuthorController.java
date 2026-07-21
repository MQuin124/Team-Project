package com.book_database.book_database;

import com.book_database.book_database.Author;
import com.book_database.book_database.Book;
import com.book_database.book_database.AuthorRepository;
import com.book_database.book_database.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private BookRepository bookRepository;

    // 1. Create an author
    // HTTP Request Type: POST
    // Response Data: None (HttpStatus 201 Created)
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void createAuthor(@RequestBody Author author) {
        authorRepository.save(author);
    }

    // 2. Retrieve a list of books associated with an author
    // HTTP Request Type: GET
    // Response Data: JSON list of Book Objects
    @GetMapping("/{authorId}/books")
    public List<Book> getBooksByAuthor(@PathVariable Long authorId) {
        return bookRepository.findByAuthorId(authorId);
    }
}