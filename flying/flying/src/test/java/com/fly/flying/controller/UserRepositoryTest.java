package com.fly.flying.controller;

import com.fly.flying.entity.User;
import com.fly.flying.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void saveAndFindByEmail_ShouldReturnSavedUser() {
        User user = new User();
        user.setEmail("test.crew@flying.local");
        user.setPassword("hashed_password");
        user.setFirstName("Алексей");
        user.setLastName("Смирнов");
        user.setCreatedAt(LocalDateTime.now());

        userRepository.save(user);

        Optional<User> found = userRepository.findByEmail("test.crew@flying.local");
        assertTrue(found.isPresent());
        assertEquals("Алексей", found.get().getFirstName());
        assertTrue(userRepository.existsByEmail("test.crew@flying.local"));
    }
}