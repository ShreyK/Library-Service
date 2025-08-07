package org.shrey.books.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class BookResponseDTO {
    private Long bookId;
    private String title;
    private String author;
    private Integer count;
}
