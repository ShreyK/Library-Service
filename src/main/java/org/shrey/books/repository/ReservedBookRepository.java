package org.shrey.books.repository;

import org.shrey.books.entity.ReservedBook;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservedBookRepository extends JpaRepository<ReservedBook, Long> {

    List<ReservedBook> findByBookId(Long userId);
    List<ReservedBook> findByUserId(Long userId);

    @Query("SELECT r FROM ReservedBook r WHERE r.book.author LIKE %:author%")
    List<ReservedBook> findByAuthor(@Param("author") String author);

    @Query("SELECT r FROM ReservedBook r WHERE r.dueDate < :dueDate AND r.returned = false")
    List<ReservedBook> findByDue(@Param("dueDate") LocalDate dueDate);


}
