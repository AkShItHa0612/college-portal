package com.example.demo.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import com.example.demo.model.Faculty;

@DataJpaTest
class FacultyRepositoryTest {

    @Autowired
    private FacultyRepository facultyRepository;

    @Test
    void testSaveFaculty() {
        Faculty f = new Faculty("Java", "John");
        Faculty saved = facultyRepository.save(f);

        assertNotNull(saved.getId());
        assertEquals("Java", saved.getSubject());
        assertEquals("John", saved.getName());
    }

    @Test
    void testFindAllFaculty() {
        facultyRepository.save(new Faculty("DSA", "Priya"));
        List<Faculty> list = facultyRepository.findAll();

        assertTrue(list.size() > 0);
    }
}
