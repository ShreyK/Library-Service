package org.shrey.books.controller;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.shrey.books.dto.BookDTO;
import org.shrey.books.dto.BookResponseDTO;
import org.shrey.books.entity.Book;
import org.shrey.books.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/book")
@RequiredArgsConstructor
@Slf4j
public class BookController {

    final BookService bookService;

    @GetMapping
    public ResponseEntity<List<BookResponseDTO>> findAllAvailableBooks() {
        log.info("Request for all available books");
        return ResponseEntity.ok(bookService.findAllAvailableBooks());
    }

    @GetMapping("/{search}")
    public ResponseEntity<List<BookResponseDTO>> searchBooks(@PathVariable String search) {
        log.info("Request for book search {}", search);
        return ResponseEntity.ok(bookService.searchBooks(search));
    }

    @PostMapping()
    public ResponseEntity<BookResponseDTO> addBook(@RequestBody BookDTO book) {
        log.info("Request to add new book {}", book);
        BookResponseDTO response = bookService.addBook(book);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        log.info("Request to delete book with id {}", id);
        bookService.deleteBook(id);
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookResponseDTO> updateBook(@PathVariable Long id, @RequestBody BookDTO book) {
        log.info("Request to update book with id {} to {}", id, book);
        BookResponseDTO updatedBook = bookService.updateBook(id, book);
        return ResponseEntity.status(HttpStatus.OK).body(updatedBook);
    }
}
