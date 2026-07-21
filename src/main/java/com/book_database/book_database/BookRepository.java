package com.book_database.book_database;

import com.book_database.book_database.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, String> {
    // Custom method to fetch books by the author's ID
    List<Book> findByAuthorId(Long authorId);
}