package com.example.demo.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import com.example.demo.model.User;

@DataJpaTest
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @Test
    void testSaveUserAndFindByEmail() {
        // given
        User user = new User("testuser@mru.com", "plainpwd", "STUDENT");

        // when
        userRepository.save(user);
        User found = userRepository.findByEmail("testuser@mru.com");

        // then
        assertNotNull(found);
        assertEquals("testuser@mru.com", found.getEmail());
        assertEquals("STUDENT", found.getRole());
    }

    @Test
    void testFindByEmailNotFoundReturnsNull() {
        // when
        User found = userRepository.findByEmail("no-one@mru.com");

        // then
        assertNull(found);
    }
}
