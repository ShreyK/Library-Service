package org.shrey.books.service;

import lombok.RequiredArgsConstructor;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.shrey.books.dto.BookDTO;
import org.shrey.books.entity.Book;
import org.shrey.books.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;

@DataJpaTest
@Import(BookService.class)
public class BookServiceTests {

    @Autowired
    BookService bookService;

    @Autowired
    BookRepository bookRepository;

    @Test
    void addBookTest() {
        BookDTO book = new BookDTO("book", "author", 2);
        bookService.addBook(book);

        Book savedBook = bookRepository.findByTitleAndAuthor("book", "author");
        Assertions.assertThat(savedBook.getStock()).isEqualTo(2);
        book = new BookDTO("book", "author", 1);
        bookService.addBook(book);

        savedBook = bookRepository.findByTitleAndAuthor("book", "author");
        Assertions.assertThat(savedBook.getStock()).isEqualTo(3);
    }

    @Test
    void removeBookTest() {

    }

    @Test
    void updateBookTest() {
    }

    @Test
    void searchBookTest() {

    }

    @Test
    void findAllBooksTest() {

    }

}
