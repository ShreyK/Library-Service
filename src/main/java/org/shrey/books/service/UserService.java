package org.shrey.books.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.shrey.books.dto.ReservedBookResponseDTO;
import org.shrey.books.dto.UserDTO;
import org.shrey.books.dto.UserResponseDTO;
import org.shrey.books.entity.ReservedBook;
import org.shrey.books.entity.User;
import org.shrey.books.exception.UserNotFoundException;
import org.shrey.books.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserService {

    final UserRepository userRepository;

    private UserResponseDTO convertToResponseDTO(User user) {
        return new UserResponseDTO(user.getId(), user.getName(), user.getEmail(), user.getBalance());
    }

    private ReservedBookResponseDTO convertToResponseDTO(ReservedBook book) {
        return new ReservedBookResponseDTO(book.getId(), book.getDueDate(), book.getBook().getId(), book.getUser().getId());
    }

    public List<UserResponseDTO> getAllUsers() {
        List<UserResponseDTO> users = userRepository.findAll().stream().map(this::convertToResponseDTO).collect(Collectors.toList());
        log.info("Found {} users", users.size());
        return users;
    }

    public UserResponseDTO getUserById(Long id) throws UserNotFoundException {
        User user = userRepository.findById(id).orElseThrow(UserNotFoundException::new);
        log.info("Found user with name {} and email {}", user.getName(), user.getEmail());
        return convertToResponseDTO(user);
    }

    public List<UserResponseDTO> search(String search) throws UserNotFoundException {
        List<UserResponseDTO> user = userRepository.search(search);
        if (user.isEmpty()) {
            throw new UserNotFoundException();
        }
        log.info("Found {} user(s) with name or email", user.size());
        return user;
    }

    public UserResponseDTO addUser(UserDTO userDTO) {
        User user = new User();
        user.setEmail(userDTO.getEmail());
        user.setName(userDTO.getName());
        log.info("Saved new user {} with email {} ", user.getName(), user.getEmail());
        return convertToResponseDTO(userRepository.save(user));
    }

    public List<ReservedBookResponseDTO> getReservedBooksByUserId(Long userId) throws UserNotFoundException {
        User user = userRepository.findById(userId).orElseThrow(UserNotFoundException::new);
        List<ReservedBook> reservedBooks = user.getReservedBooks();
        log.info("User has {} books reserved", reservedBooks.size());
        return reservedBooks.stream().map(this::convertToResponseDTO).collect(Collectors.toList());
    }

    public List<ReservedBookResponseDTO> getDueBooksByUserId(Long userId) throws UserNotFoundException {
        if (!userRepository.existsById(userId)) {
            throw new UserNotFoundException();
        }
        return userRepository.findReservedBooksByUserId(userId, LocalDate.now());
    }

    public List<UserResponseDTO> getUsersWithBalance() {
        List<UserResponseDTO> users = userRepository.findUsersWithBalance();
        log.info("Found {} users with balance owing", users.size());
        return users;
    }
}
