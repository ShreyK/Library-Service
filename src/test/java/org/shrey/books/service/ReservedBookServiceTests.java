package org.shrey.books.service;

import lombok.RequiredArgsConstructor;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.shrey.books.dto.ReservedBookDTO;
import org.shrey.books.entity.Book;
import org.shrey.books.entity.User;
import org.shrey.books.exception.BookNotFoundException;
import org.shrey.books.repository.BookRepository;
import org.shrey.books.repository.ReservedBookRepository;
import org.shrey.books.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.context.annotation.Import;

@DataJpaTest
@Import(ReservedBookService.class)
public class ReservedBookServiceTests {

    @Autowired
    ReservedBookRepository reservedBookRepository;
    @Autowired
    ReservedBookService reservedBookService;

    @Autowired
    BookRepository bookRepository;
    @Autowired
    UserRepository userRepository;

    @Test
    void findAllReservedBooksTest() {
        ReservedBookDTO reservedBookDTO = new ReservedBookDTO(1L, 1L);
        Assertions.assertThatThrownBy( () -> reservedBookService.reserveBook(reservedBookDTO)).isInstanceOf(BookNotFoundException.class);

        Book book = new Book();
        book.setStock(2);
        book.setTitle("book");
        book.setAuthor("author");
        bookRepository.save(book);

        User user = new User();
        user.setName("user");
        user.setEmail("email");
        userRepository.save(user);

        reservedBookService.reserveBook(reservedBookDTO);
        Assertions.assertThat(reservedBookRepository.findByBookId(1L).size()).isEqualTo(1);
    }
}
