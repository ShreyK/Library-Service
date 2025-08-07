package org.shrey.books.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ReservedBookDTO {
    private Long book_id;
    private Long user_id;
}
