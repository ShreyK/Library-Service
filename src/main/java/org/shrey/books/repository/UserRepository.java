package org.shrey.books.repository;

import org.shrey.books.dto.ReservedBookResponseDTO;
import org.shrey.books.dto.UserResponseDTO;
import org.shrey.books.entity.ReservedBook;
import org.shrey.books.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    @Query("SELECT new org.shrey.books.dto.UserResponseDTO(u.id, u.name, u.email, u.balance)" +
            "FROM User u WHERE u.name LIKE %:search% OR u.email LIKE %:search%")
    List<UserResponseDTO> search(@Param("search") String search);

    @Query("SELECT new org.shrey.books.dto.ReservedBookResponseDTO(r.id, r.dueDate, r.book.id, r.user.id) " +
            "FROM ReservedBook r JOIN User u WHERE u.id = :userId AND r.dueDate < :currDate")
    List<ReservedBookResponseDTO> findReservedBooksByUserId(@Param("userId") Long userId, @Param("currDate") LocalDate currDate);

    @Query("SELECT new org.shrey.books.dto.UserResponseDTO(u.id, u.name, u.email, u.balance) " +
            "FROM User u WHERE u.balance > 0 ORDER BY u.balance DESC")
    List<UserResponseDTO> findUsersWithBalance();
}
