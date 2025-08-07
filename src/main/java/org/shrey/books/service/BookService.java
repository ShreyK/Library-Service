package org.shrey.books.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.shrey.books.dto.BookDTO;
import org.shrey.books.dto.BookResponseDTO;
import org.shrey.books.entity.Book;
import org.shrey.books.exception.BookNotFoundException;
import org.shrey.books.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookService {

    final BookRepository bookRepository;

    private BookResponseDTO convertToResponseDTO(Book book) {
        return new BookResponseDTO(book.getId(), book.getTitle(), book.getAuthor(), book.getStock());
    }

    public List<BookResponseDTO> findAllAvailableBooks() {
        List<Book> books = bookRepository.findBooksNotReserved();
        log.info("Found {} books that are currently available", books.size());
        return books.stream().map(this::convertToResponseDTO).collect(Collectors.toList());
    }

    public List<BookResponseDTO> searchBooks(String search) {
        List<Book> searchedBooks = bookRepository.searchBooks(search);
        log.info("Found {} books based on search {}", searchedBooks.size(), search);
        return searchedBooks.stream().map(this::convertToResponseDTO).collect(Collectors.toList());
    }

    @Transactional
    public BookResponseDTO addBook(BookDTO book) {
        Book foundBook = bookRepository.findByTitleAndAuthor(book.getTitle(), book.getAuthor());
        if (foundBook == null) {
            Book bookEntity = new Book();
            bookEntity.setTitle(book.getTitle());
            bookEntity.setAuthor(book.getAuthor());
            bookEntity.setStock(book.getCount() == null ? 1 : book.getCount());
            log.info("Adding book {}", bookEntity);

            return convertToResponseDTO(bookRepository.save(bookEntity));
        } else {
            foundBook.setStock(foundBook.getStock() + book.getCount());
            return convertToResponseDTO(bookRepository.save(foundBook));
        }
    }

    @Transactional
    public BookResponseDTO updateBook(Long id, BookDTO bookDTO) throws BookNotFoundException {
        return bookRepository.findById(id).map(book -> {
            book.setTitle(bookDTO.getTitle());
            book.setAuthor(bookDTO.getAuthor());
            book.setStock(bookDTO.getCount());
            log.info("Updating book {}", book);
            return convertToResponseDTO(bookRepository.save(book));
        }).orElseThrow(BookNotFoundException::new);
    }

    @Transactional
    public void deleteBook(Long id) throws BookNotFoundException {
        Book book = bookRepository.findById(id).orElseThrow(BookNotFoundException::new);
        log.info("Deleting book {}", book);
        bookRepository.delete(book);
    }
}
