package org.shrey.books.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
public class BookDTO {
    private String title;
    private String author;
    private Integer count;
}
