package org.shrey.books.service;

import lombok.RequiredArgsConstructor;
import org.shrey.books.repository.UserRepository;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

@DataJpaTest
@RequiredArgsConstructor
public class UserServiceTests {

    private final UserRepository userRepository;
    private final UserService userService;
}
