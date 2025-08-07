package org.shrey.books.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.shrey.books.dto.BookResponseDTO;
import org.shrey.books.dto.ReservedBookDTO;
import org.shrey.books.dto.ReservedBookResponseDTO;
import org.shrey.books.entity.Book;
import org.shrey.books.entity.ReservedBook;
import org.shrey.books.entity.User;
import org.shrey.books.exception.BookNotAvailableException;
import org.shrey.books.exception.BookNotFoundException;
import org.shrey.books.exception.ReservedBookNotFoundException;
import org.shrey.books.exception.UserNotFoundException;
import org.shrey.books.repository.BookRepository;
import org.shrey.books.repository.ReservedBookRepository;
import org.shrey.books.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class ReservedBookService {

    final int AMOUNT_PER_DAY = 10;

    final ReservedBookRepository reservedBookRepository;
    final BookRepository bookRepository;
    final UserRepository userRepository;

    private ReservedBookResponseDTO convertToResponseDTO(ReservedBook book) {
        return new ReservedBookResponseDTO(book.getId(), book.getDueDate(), book.getBook().getId(), book.getUser().getId());
    }

    public List<ReservedBookResponseDTO> findAllReservedBooks() {
        return reservedBookRepository.findAll().stream().map(this::convertToResponseDTO).collect(Collectors.toList());
    }

    public List<ReservedBookResponseDTO> findDueReservedBooks() {
        return reservedBookRepository.findByDue(LocalDate.now()).stream().map(this::convertToResponseDTO).collect(Collectors.toList());
    }

    public List<ReservedBookResponseDTO> findAllReservedBooksByBookId(Long bookId) {
        return reservedBookRepository.findByBookId(bookId).stream().map(this::convertToResponseDTO).collect(Collectors.toList());
    }

    public List<ReservedBookResponseDTO> findAllReservedBooksByUserId(Long userId) {
        return reservedBookRepository.findByUserId(userId).stream().map(this::convertToResponseDTO).collect(Collectors.toList());
    }

    public List<ReservedBookResponseDTO> findAllReservedBooksByAuthor(String author) {
        return reservedBookRepository.findByAuthor(author).stream().map(this::convertToResponseDTO).collect(Collectors.toList());
    }

    public ReservedBookResponseDTO reserveBook(ReservedBookDTO reservedBookDTO)
            throws BookNotAvailableException, BookNotFoundException, UserNotFoundException {
        Book book = bookRepository.findById(reservedBookDTO.getBook_id()).orElseThrow(BookNotFoundException::new);
        User user = userRepository.findById(reservedBookDTO.getUser_id()).orElseThrow(UserNotFoundException::new);
        if (book.getStock() == 0) {
            throw new BookNotAvailableException();
        }
        book.setStock(book.getStock() - 1);
        bookRepository.save(book);

        ReservedBook reservedBook = new ReservedBook();
        reservedBook.setBook(book);
        reservedBook.setUser(user);
        reservedBook.setDueDate(LocalDate.now().plusDays(7));
        log.info("Added Reserved Book: {}", reservedBook);
        return convertToResponseDTO(reservedBookRepository.save(reservedBook));
    }

    public ReservedBookResponseDTO returnReservedBook(Long reservedBookId) throws ReservedBookNotFoundException {
        ReservedBook reservedBook = reservedBookRepository.findById(reservedBookId).orElseThrow(ReservedBookNotFoundException::new);
        User user = reservedBook.getUser();
        LocalDate now = LocalDate.now();
        if (reservedBook.getDueDate().isAfter(now)) {
            int dueDays = now.compareTo(reservedBook.getDueDate());
            int penalty = dueDays * AMOUNT_PER_DAY;
            user.setBalance(user.getBalance() + penalty);
            log.info("Penalty for returning book after due date: {} for user {} with new total balance {}",
                    penalty, user.getName(), user.getBalance());
            userRepository.save(reservedBook.getUser());
        }
        reservedBook.setReturned(true);
        log.info("Returned Reserved Book: {} by user {}", reservedBook, user.getName());
        return convertToResponseDTO(reservedBookRepository.save(reservedBook));
    }

}
