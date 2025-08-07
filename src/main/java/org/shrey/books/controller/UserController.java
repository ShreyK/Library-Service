package org.shrey.books.controller;

import lombok.RequiredArgsConstructor;
import org.shrey.books.dto.ReservedBookResponseDTO;
import org.shrey.books.dto.UserDTO;
import org.shrey.books.dto.UserResponseDTO;
import org.shrey.books.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    final UserService userService;

    @GetMapping
    public ResponseEntity<List<UserResponseDTO>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/{userId}")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable Long userId) {
        return ResponseEntity.ok(userService.getUserById(userId));
    }

    @GetMapping("/{userId}/reserved")
    public ResponseEntity<List<ReservedBookResponseDTO>> getReservedBooksByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(userService.getReservedBooksByUserId(userId));
    }

    @GetMapping("/{userId}/due")
    public ResponseEntity<List<ReservedBookResponseDTO>> getDueBooksByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(userService.getDueBooksByUserId(userId));
    }

    @PostMapping
    public ResponseEntity<UserResponseDTO> addUser(@RequestBody UserDTO userDTO) {
        return ResponseEntity.ok(userService.addUser(userDTO));
    }

    @GetMapping("/balance")
    public ResponseEntity<List<UserResponseDTO>> getUsersWithBalance() {
        return ResponseEntity.ok(userService.getUsersWithBalance());
    }

}
