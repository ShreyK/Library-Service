package org.shrey.books.controller;

import lombok.RequiredArgsConstructor;
import org.shrey.books.dto.ReservedBookDTO;
import org.shrey.books.dto.ReservedBookResponseDTO;
import org.shrey.books.service.ReservedBookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reserve")
@RequiredArgsConstructor
public class ReservedBookController {

    private final ReservedBookService reservedBookService;

    @GetMapping
    public ResponseEntity<List<ReservedBookResponseDTO>> findAllReservedBooks() {
        return ResponseEntity.ok(reservedBookService.findAllReservedBooks());
    }

    @GetMapping("/due")
    public ResponseEntity<List<ReservedBookResponseDTO>> findDueReservedBooks() {
        return ResponseEntity.ok(reservedBookService.findDueReservedBooks());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ReservedBookResponseDTO>> findAllReservedBooksByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(reservedBookService.findAllReservedBooksByUserId(userId));
    }

    @GetMapping("/book/{bookId}")
    public ResponseEntity<List<ReservedBookResponseDTO>> findAllReservedBooksByBookId(@PathVariable Long bookId) {
        return ResponseEntity.ok(reservedBookService.findAllReservedBooksByBookId(bookId));
    }

    @GetMapping("/author/{authorName}")
    public ResponseEntity<List<ReservedBookResponseDTO>> findAllReservedBooksByAuthor(@PathVariable String authorName) {
        return ResponseEntity.ok(reservedBookService.findAllReservedBooksByAuthor(authorName));
    }

    @PostMapping
    public ResponseEntity<ReservedBookResponseDTO> reserveBook(@RequestBody ReservedBookDTO reserveBookDTO) {
        return ResponseEntity.ok(reservedBookService.reserveBook(reserveBookDTO));
    }

    @PostMapping("/{reservedBookId}")
    public ResponseEntity<ReservedBookResponseDTO> returnBook(@PathVariable Long reservedBookId) {
        return ResponseEntity.ok(reservedBookService.returnReservedBook(reservedBookId));
    }
}
