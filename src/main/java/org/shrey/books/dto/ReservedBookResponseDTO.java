package org.shrey.books.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class ReservedBookResponseDTO {
    private Long id;
    private LocalDate dueDate;
    private Long bookId;
    private Long userId;
}
