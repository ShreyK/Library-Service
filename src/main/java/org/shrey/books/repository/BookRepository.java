package org.shrey.books.repository;

import org.shrey.books.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    Book findByTitleAndAuthor(String title, String author);

    @Query("SELECT b FROM Book b WHERE b.stock > 0")
    List<Book> findBooksNotReserved();

    @Query("SELECT b FROM Book b WHERE b.author LIKE %:search% OR b.title LIKE %:search%")
    List<Book> searchBooks(@Param("search") String search);
}
